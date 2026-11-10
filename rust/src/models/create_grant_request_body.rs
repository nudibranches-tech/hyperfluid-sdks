// this file is @generated
use super::effect::Effect;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateGrantRequestBody {
    pub effect: Option<Effect>,

    pub permission_id: uuid::Uuid,

    /// Optional exact-resource anchor: the immutable DB id of the one resource
    /// this grant targets. Set it (with `scope_path` = that resource's exact path,
    /// no wildcard) for a grant managed from the resource itself — it then
    /// survives a slug rename and is cascade-removed when the resource is deleted.
    /// Omit for a path/pattern grant.
    pub resource_uuid: Option<Option<uuid::Uuid>>,

    /// Optional scope: a path in the org resource tree (exact, an ancestor
    /// folder, or a `*`-suffixed wildcard), interpreted within the permission's
    /// own resource family. Omit (or empty) for an org-wide grant. The resource
    /// *type* is derived from `permission_id` — never sent — so a grant's type
    /// can't drift from the permission it gates.
    pub scope_path: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGrantRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permission_id: uuid::Uuid) -> Self {
        Self {
            effect: None,
            permission_id,
            resource_uuid: None,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `effect`.
    #[must_use]
    pub fn effect(mut self, effect: impl Into<Effect>) -> Self {
        self.effect = Some(effect.into());
        self
    }

    /// Sets `resource_uuid`.
    #[must_use]
    pub fn resource_uuid(mut self, resource_uuid: impl Into<uuid::Uuid>) -> Self {
        self.resource_uuid = Some(Some(resource_uuid.into()));
        self
    }

    /// Sends `resource_uuid` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_uuid(mut self) -> Self {
        self.resource_uuid = Some(None);
        self
    }

    /// Sets `scope_path`.
    #[must_use]
    pub fn scope_path(mut self, scope_path: impl Into<String>) -> Self {
        self.scope_path = Some(Some(scope_path.into()));
        self
    }

    /// Sends `scope_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_scope_path(mut self) -> Self {
        self.scope_path = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateGrantRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("effect")?;
        let field_1 = fields.required("permission_id")?;
        let field_2 = fields.nullable("resource_uuid")?;
        let field_3 = fields.nullable("scope_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            effect: field_0,
            permission_id: field_1,
            resource_uuid: field_2,
            scope_path: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateGrantRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "effect", &self.effect)?;
        out.put("permission_id", &self.permission_id)?;
        crate::models::codec::put_some(out, "resource_uuid", &self.resource_uuid)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateGrantRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateGrantRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
