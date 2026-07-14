const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    list: [],
    loading: false
  },

  onLoad() {
    this.loadList();
  },

  loadList() {
    this.setData({ loading: true });
    get('/api/admin/topic/list').then(data => {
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
    post('/api/admin/topic/review', { id, status }).then(() => {
      wx.showToast({ title: '审核成功', icon: 'success' });
      this.loadList();
    });
  }
});
