const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    list: [],
    status: 0,
    loading: false
  },

  onLoad() {
    this.loadList();
  },

  switchTab(e) {
    this.setData({ status: e.currentTarget.dataset.status });
    this.loadList();
  },

  loadList() {
    this.setData({ loading: true });
    get(`/api/teacher/proposal/list?status=${this.data.status}`).then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status)
      }));
      this.setData({ list, loading: false });
    });
  },

  review(e) {
    const { id, status } = e.currentTarget.dataset;
    const action = status === 1 ? '通过' : '不通过';
    wx.showModal({
      title: '审核',
      content: `确定要标记为${action}吗？`,
      success: (res) => {
        if (res.confirm) {
          post('/api/teacher/proposal/review', { id, status, comment: '' }).then(() => {
            wx.showToast({ title: '审核成功', icon: 'success' });
            this.loadList();
          });
        }
      }
    });
  }
});
