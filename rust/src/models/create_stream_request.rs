// this file is @generated
use super::create_node_request::CreateNodeRequest;

/// Create a node, step by step.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateStreamRequest {
    /// Then start the Builder on version 1 (a product made from a drafted Spec), as
    /// `POST .../changes/{change_id}/build` would.
    pub build: Option<bool>,

    /// The caller's saved New product the app is made from: once the app exists, the draft is
    /// marked as used for it (kept, its pages sending on to the app's).
    pub draft_id: Option<Option<uuid::Uuid>>,

    pub node: CreateNodeRequest,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateStreamRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(node: CreateNodeRequest) -> Self {
        Self {
            build: None,
            draft_id: None,
            node,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `build`.
    #[must_use]
    pub fn build(mut self, build: impl Into<bool>) -> Self {
        self.build = Some(build.into());
        self
    }

    /// Sets `draft_id`.
    #[must_use]
    pub fn draft_id(mut self, draft_id: impl Into<uuid::Uuid>) -> Self {
        self.draft_id = Some(Some(draft_id.into()));
        self
    }

    /// Sends `draft_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_draft_id(mut self) -> Self {
        self.draft_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateStreamRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.nullable("draft_id")?;
        let field_2 = fields.required("node")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            draft_id: field_1,
            node: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateStreamRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        crate::models::codec::put_some(out, "draft_id", &self.draft_id)?;
        out.put("node", &self.node)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateStreamRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateStreamRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
