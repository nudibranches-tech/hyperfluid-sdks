// this file is @generated

/// Audit payload for one step of Yggdrasil's process. `action` is a stable machine key
/// (`approved`, `approval_dismissed`, `apply_queued`, `applied`, `apply_bounced`, `release_cut`,
/// `signed_off`, `pinned`, `returned`, `run_started`, `shipped`); `actor_kind` is `human`, `ai` or
/// `system`; `on_behalf_of` names the person a job or the AI acted for. `details` carries the
/// step's own facts as strings (a layer, a hash, a release number, an environment, "no second
/// person" under Solo), never a credential or file content.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct YggdrasilProcessLog {
    pub action: String,

    pub actor_id: Option<uuid::Uuid>,

    pub actor_kind: String,

    pub change_id: Option<uuid::Uuid>,

    pub details: std::collections::HashMap<String, serde_json::Value>,

    pub harbor_id: uuid::Uuid,

    pub on_behalf_of: Option<uuid::Uuid>,

    pub product_id: uuid::Uuid,

    pub release_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggdrasilProcessLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        actor_kind: impl Into<String>,
        details: std::collections::HashMap<String, serde_json::Value>,
        harbor_id: uuid::Uuid,
        product_id: uuid::Uuid,
    ) -> Self {
        Self {
            action: action.into(),
            actor_id: None,
            actor_kind: actor_kind.into(),
            change_id: None,
            details,
            harbor_id,
            on_behalf_of: None,
            product_id,
            release_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggdrasilProcessLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("actor_id")?;
        let field_2 = fields.required("actor_kind")?;
        let field_3 = fields.optional("change_id")?;
        let field_4 = fields.required("details")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.optional("on_behalf_of")?;
        let field_7 = fields.required("product_id")?;
        let field_8 = fields.optional("release_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor_id: field_1,
            actor_kind: field_2,
            change_id: field_3,
            details: field_4,
            harbor_id: field_5,
            on_behalf_of: field_6,
            product_id: field_7,
            release_id: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggdrasilProcessLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "actor_id", &self.actor_id)?;
        out.put("actor_kind", &self.actor_kind)?;
        crate::models::codec::put_some(out, "change_id", &self.change_id)?;
        out.put("details", &self.details)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "on_behalf_of", &self.on_behalf_of)?;
        out.put("product_id", &self.product_id)?;
        crate::models::codec::put_some(out, "release_id", &self.release_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggdrasilProcessLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggdrasilProcessLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
