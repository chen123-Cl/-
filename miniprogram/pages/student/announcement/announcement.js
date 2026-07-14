const { get } = require('../../../utils/request');
const { formatTime } = require('../../../utils/util');

Page({
  data: {
    announcements: [],
    loading: false
  },

  onLoad() {
    this.loadAnnouncements();
  },

  loadAnnouncements() {
    this.setData({ loading: true });
    get('/api/student/announcement/list').then(data => {
      const list = (data || []).map(item => ({
        ...item,
        createTimeText: formatTime(item.createTime)
      }));
      this.setData({ announcements: list, loading: false });
    });
  }
});
