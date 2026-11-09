// this file is @generated
use super::condition::Condition;

/// An org-global authorization guardrail (the restrictive counterpart to a
/// per-principal [`Grant`]). For any request matching `(action, resource)`,
/// access is denied unless every requirement holds — evaluated for *all*
/// principals, ANDed into the decision after the identity allow/deny pass.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationPolicy {
    /// Action pattern: exact (`secret:read`) or `<type>:*` wildcard (`secret:*`).
    pub action: String,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// All must hold for access; otherwise the guardrail denies.
    pub requirements: Vec<Condition>,

    /// Resource id pattern within `resource_type` (exact / ancestor folder /
    /// `*`-suffixed wildcard, e.g. `prod/asia/*`).
    pub resource_id: String,

    pub resource_type: String,

    /// Two-tier key — see `Grant::resource_uuid`. `Some` = attached (the
    /// bucket-policy analogue, immune to slug-reuse snap-back); `None` = the
    /// org-global SCP pattern.
    pub resource_uuid: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationPolicy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        requirements: Vec<Condition>,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            description: None,
            id,
            organization_id,
            requirements,
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            resource_uuid: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationPolicy {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.required("requirements")?;
        let field_5 = fields.required("resource_id")?;
        let field_6 = fields.required("resource_type")?;
        let field_7 = fields.optional("resource_uuid")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            description: field_1,
            id: field_2,
            organization_id: field_3,
            requirements: field_4,
            resource_id: field_5,
            resource_type: field_6,
            resource_uuid: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationPolicy {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("requirements", &self.requirements)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("resource_type", &self.resource_type)?;
        crate::models::codec::put_some(out, "resource_uuid", &self.resource_uuid)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationPolicy {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationPolicy {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
