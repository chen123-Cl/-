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
    get(`/api/teacher/midterm/list?status=${this.data.status}`).then(data => {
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
    post('/api/teacher/midterm/review', { id, status, comment: '' }).then(() => {
      wx.showToast({ title: '审核成功', icon: 'success' });
      this.loadList();
    });
  }
});
