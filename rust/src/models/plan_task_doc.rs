// this file is @generated
use super::task_kind::TaskKind;

/// One step of the Plan. Executors and statuses are not here: they change without editing the Plan.
#[derive(Clone, Debug, PartialEq)]
pub struct PlanTaskDoc {
    /// Task keys that must finish first: providers before consumers.
    pub depends_on: Option<Vec<String>>,

    /// Item keys the Task is about.
    pub items: Option<Vec<String>>,

    /// `t1`, `t2`…, stable for the life of the Plan.
    pub key: String,

    pub kind: TaskKind,

    /// The node path (`shop/api`) the Task works on.
    pub node: String,

    /// Where the code lives, as globs from the repository root.
    pub paths: Option<Vec<String>>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlanTaskDoc {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        key: impl Into<String>,
        kind: impl Into<TaskKind>,
        node: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            depends_on: None,
            items: None,
            key: key.into(),
            kind: kind.into(),
            node: node.into(),
            paths: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `depends_on`.
    #[must_use]
    pub fn depends_on(mut self, depends_on: impl Into<Vec<String>>) -> Self {
        self.depends_on = Some(depends_on.into());
        self
    }

    /// Sets `items`.
    #[must_use]
    pub fn items(mut self, items: impl Into<Vec<String>>) -> Self {
        self.items = Some(items.into());
        self
    }

    /// Sets `paths`.
    #[must_use]
    pub fn paths(mut self, paths: impl Into<Vec<String>>) -> Self {
        self.paths = Some(paths.into());
        self
    }
}

impl crate::models::codec::Decode for PlanTaskDoc {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("depends_on")?;
        let field_1 = fields.optional("items")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("node")?;
        let field_5 = fields.optional("paths")?;
        let field_6 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            depends_on: field_0,
            items: field_1,
            key: field_2,
            kind: field_3,
            node: field_4,
            paths: field_5,
            title: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlanTaskDoc {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "depends_on", &self.depends_on)?;
        crate::models::codec::put_some(out, "items", &self.items)?;
        out.put("key", &self.key)?;
        out.put("kind", &self.kind)?;
        out.put("node", &self.node)?;
        crate::models::codec::put_some(out, "paths", &self.paths)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlanTaskDoc {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlanTaskDoc {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
