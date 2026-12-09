// this file is @generated
use super::render_status::RenderStatus;

/// One render of a screen-state at one width. `status` absent: the capture holds no row for it
/// (shown "—", "not recorded").
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignRender {
    pub dom_hash: Option<String>,

    /// Why it was not rendered (`no_sign_in`, `no_fixture`, `not_found`, `no_path`).
    pub reason: Option<String>,

    pub status: Option<RenderStatus>,

    /// Where the console streams it from, once captured.
    pub url: Option<String>,

    pub width: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignRender {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(width: i32) -> Self {
        Self {
            dom_hash: None,
            reason: None,
            status: None,
            url: None,
            width,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignRender {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("dom_hash")?;
        let field_1 = fields.optional("reason")?;
        let field_2 = fields.optional("status")?;
        let field_3 = fields.optional("url")?;
        let field_4 = fields.required("width")?;
        let rest = fields.rest()?;
        Ok(Self {
            dom_hash: field_0,
            reason: field_1,
            status: field_2,
            url: field_3,
            width: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignRender {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "dom_hash", &self.dom_hash)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        out.put("width", &self.width)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignRender {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignRender {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
