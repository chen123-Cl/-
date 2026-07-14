const { get } = require('../../../utils/request');

Page({
  data: {
    grades: [],
    loading: false
  },

  onLoad() {
    this.loadGrades();
  },

  loadGrades() {
    this.setData({ loading: true });
    get('/api/admin/grade/statistics').then(data => {
      this.setData({ grades: data || [], loading: false });
    });
  }
});
