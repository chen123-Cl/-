const { get } = require('../../../utils/request');

Page({
  data: {
    stats: {},
    loading: false
  },

  onLoad() {
    this.loadStats();
  },

  loadStats() {
    this.setData({ loading: true });
    get('/api/admin/topic/statistics').then(data => {
      this.setData({ stats: data || {}, loading: false });
    });
  }
});
