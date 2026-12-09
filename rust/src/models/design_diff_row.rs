// this file is @generated
use super::{design_render::DesignRender, diff_status::DiffStatus, render_finding::RenderFinding};

/// One row of Change › Design.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignDiffRow {
    pub after: Option<DesignRender>,

    pub before: Option<DesignRender>,

    pub changed: bool,

    pub findings_fixed: Vec<RenderFinding>,

    pub findings_new: Vec<RenderFinding>,

    pub screen_id: String,

    pub screen_key: String,

    pub state: String,

    pub status: DiffStatus,

    pub width: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignDiffRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changed: bool,
        findings_fixed: Vec<RenderFinding>,
        findings_new: Vec<RenderFinding>,
        screen_id: impl Into<String>,
        screen_key: impl Into<String>,
        state: impl Into<String>,
        status: impl Into<DiffStatus>,
        width: i32,
    ) -> Self {
        Self {
            after: None,
            before: None,
            changed,
            findings_fixed,
            findings_new,
            screen_id: screen_id.into(),
            screen_key: screen_key.into(),
            state: state.into(),
            status: status.into(),
            width,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignDiffRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("after")?;
        let field_1 = fields.optional("before")?;
        let field_2 = fields.required("changed")?;
        let field_3 = fields.required("findings_fixed")?;
        let field_4 = fields.required("findings_new")?;
        let field_5 = fields.required("screen_id")?;
        let field_6 = fields.required("screen_key")?;
        let field_7 = fields.required("state")?;
        let field_8 = fields.required("status")?;
        let field_9 = fields.required("width")?;
        let rest = fields.rest()?;
        Ok(Self {
            after: field_0,
            before: field_1,
            changed: field_2,
            findings_fixed: field_3,
            findings_new: field_4,
            screen_id: field_5,
            screen_key: field_6,
            state: field_7,
            status: field_8,
            width: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignDiffRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "after", &self.after)?;
        crate::models::codec::put_some(out, "before", &self.before)?;
        out.put("changed", &self.changed)?;
        out.put("findings_fixed", &self.findings_fixed)?;
        out.put("findings_new", &self.findings_new)?;
        out.put("screen_id", &self.screen_id)?;
        out.put("screen_key", &self.screen_key)?;
        out.put("state", &self.state)?;
        out.put("status", &self.status)?;
        out.put("width", &self.width)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignDiffRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignDiffRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
