const { get } = require('../../../utils/request');

Page({
  data: {
    defenseInfo: null,
    scores: [],
    loading: false
  },

  onLoad() {
    this.loadDefenseInfo();
  },

  loadDefenseInfo() {
    this.setData({ loading: true });
    Promise.all([
      get('/api/student/defense/my'),
      get('/api/student/defense/scores')
    ]).then(([info, scores]) => {
      this.setData({ defenseInfo: info, scores: scores || [], loading: false });
    });
  }
});
