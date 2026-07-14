const { get } = require('../../../utils/request');

Page({
  data: {
    grade: null,
    loading: false
  },

  onLoad() {
    this.loadGrade();
  },

  loadGrade() {
    this.setData({ loading: true });
    get('/api/student/grade/my').then(data => {
      this.setData({ grade: data, loading: false });
    });
  }
});
