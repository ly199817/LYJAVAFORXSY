ctx.api.openCreateForm({
    objectApiKey: "keyAccount__c",
    businessType: "defaultBusiType",
    config: {
      // refer: {
      //     referItemApiKey: 'territory',
      //     referRecordId: 4077515573938281
      // },
      enableDraft: false,
      values: {
        customerArea__c: {
          id: 4077515573938281,
          name: "区域名称", // 可选，但建议提供以提高可读性
        },
        customerType__c: 1, //单选类型字段（值为选项值的APICODE）
        customerAddr__c: "上海市浦东新区东方路100号",
      },
    },
  })
  .then((result) => {
    //保存完成后弹出数据id
    if (result.operation == "save") {
      alert("保存成功");
      ctx.api.openDetailPage({
        objectApiKey: result.record._object_api_key,
        recordId: result.record.id,
      });
    }
  });
