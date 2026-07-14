const { get, post } = require('../../../utils/request');
const { getStatusText, getStatusClass } = require('../../../utils/util');

Page({
  data: {
    students: [],
    loading: false
  },

  onLoad(options) {
    this.topicId = options.topicId;
    this.loadStudents();
  },

  loadStudents() {
    this.setData({ loading: true });
    get(`/api/teacher/topic/students/${this.topicId}`).then(data => {
      const list = (data || []).map(item => ({
        ...item,
        statusText: getStatusText(item.status),
        statusClass: getStatusClass(item.status)
      }));
      this.setData({ students: list, loading: false });
    });
  },

  confirm(e) {
    const { id, status } = e.currentTarget.dataset;
    const action = status === 1 ? '确认' : '拒绝';
    wx.showModal({
      title: '提示',
      content: `确定要${action}该学生吗？`,
      success: (res) => {
        if (res.confirm) {
          post('/api/teacher/topic/confirm', { id, status }).then(() => {
            wx.showToast({ title: `${action}成功`, icon: 'success' });
            this.loadStudents();
          });
        }
      }
    });
  }
});
