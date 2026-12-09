// this file is @generated
use super::place_model_view::PlaceModelView;

/// An infrastructure resource of a place, from the ledger (a Postgres cluster or user, a bucket,
/// a secret). A Preview lists the secrets of every Preview of the product, which it shares.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlaceResourceView {
    /// An organization resource the Spec attached (`existing`): Yggdrasil never deletes it.
    pub attached: Option<bool>,

    /// Since when it outlives its place: a decommissioned Staging or Production keeps it until
    /// "Delete data".
    pub detached_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The plan key: the resource id, or `<id>/user`.
    pub key: String,

    /// `postgres`, `postgres_user`, `bucket`, `secret`, `model_key`.
    pub kind: String,

    pub model: Option<PlaceModelView>,

    /// The platform's name of it (a secret's: `ygg/<product>/<prod|stg|preview>/<resource id>`).
    pub name: String,

    pub platform_id: Option<String>,

    /// `provisioning`, `ready`, `failed`, `retained`, `deleting`, or `awaiting_value`: a secret
    /// that holds no value yet (the apps that read it wait; set it with `PUT …/secrets/{key}`).
    pub state: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlaceResourceView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        key: impl Into<String>,
        kind: impl Into<String>,
        name: impl Into<String>,
        state: impl Into<String>,
    ) -> Self {
        Self {
            attached: None,
            detached_at: None,
            key: key.into(),
            kind: kind.into(),
            model: None,
            name: name.into(),
            platform_id: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlaceResourceView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("attached")?;
        let field_1 = fields.optional("detached_at")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.optional("model")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("platform_id")?;
        let field_7 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            attached: field_0,
            detached_at: field_1,
            key: field_2,
            kind: field_3,
            model: field_4,
            name: field_5,
            platform_id: field_6,
            state: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlaceResourceView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "attached", &self.attached)?;
        crate::models::codec::put_some(out, "detached_at", &self.detached_at)?;
        out.put("key", &self.key)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "platform_id", &self.platform_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlaceResourceView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlaceResourceView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
