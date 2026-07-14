const { get } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    selections: [],
    loading: false
  },

  onLoad() {
    this.loadMyTopics();
  },

  onPullDownRefresh() {
    this.loadMyTopics().then(() => {
      wx.stopPullDownRefresh();
    });
  },

  loadMyTopics() {
    this.setData({ loading: true });
    return get('/api/student/topic/my').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status)
      }));
      this.setData({ selections: list, loading: false });
    });
  }
});
