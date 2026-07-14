const { get, post } = require('../../../utils/request');

Page({
  data: {
    members: [],
    loading: false
  },

  onLoad() {
    this.loadMembers();
  },

  loadMembers() {
    this.setData({ loading: true });
    get('/api/teacher/score/list').then(data => {
      this.setData({ members: data || [], loading: false });
    });
  },

  inputScore(e) {
    const { studentid, groupid } = e.currentTarget.dataset;
    wx.showModal({
      title: '录入成绩',
      editable: true,
      placeholderText: '请输入分数(0-100)',
      success: (res) => {
        if (res.confirm && res.content) {
          const score = parseFloat(res.content);
          if (isNaN(score) || score < 0 || score > 100) {
            wx.showToast({ title: '请输入有效分数', icon: 'none' });
            return;
          }
          post('/api/teacher/score/input', {
            studentId: studentid,
            groupId: groupid,
            score: score,
            comment: ''
          }).then(() => {
            wx.showToast({ title: '评分成功', icon: 'success' });
            this.loadMembers();
          });
        }
      }
    });
  }
});
