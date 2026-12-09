// this file is @generated
use super::{
    data_change::DataChange, plan_edge::PlanEdge, plan_task_doc::PlanTaskDoc, touched::Touched,
};

/// The hashed Plan.
#[derive(Clone, Debug, PartialEq)]
pub struct PlanDoc {
    pub change_slug: String,

    pub data: Vec<DataChange>,

    pub edges: Vec<PlanEdge>,

    pub tasks: Vec<PlanTaskDoc>,

    pub touched: Vec<Touched>,

    pub v: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlanDoc {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        change_slug: impl Into<String>,
        data: Vec<DataChange>,
        edges: Vec<PlanEdge>,
        tasks: Vec<PlanTaskDoc>,
        touched: Vec<Touched>,
        v: i32,
    ) -> Self {
        Self {
            change_slug: change_slug.into(),
            data,
            edges,
            tasks,
            touched,
            v,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlanDoc {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change_slug")?;
        let field_1 = fields.required("data")?;
        let field_2 = fields.required("edges")?;
        let field_3 = fields.required("tasks")?;
        let field_4 = fields.required("touched")?;
        let field_5 = fields.required("v")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_slug: field_0,
            data: field_1,
            edges: field_2,
            tasks: field_3,
            touched: field_4,
            v: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlanDoc {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change_slug", &self.change_slug)?;
        out.put("data", &self.data)?;
        out.put("edges", &self.edges)?;
        out.put("tasks", &self.tasks)?;
        out.put("touched", &self.touched)?;
        out.put("v", &self.v)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlanDoc {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlanDoc {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
