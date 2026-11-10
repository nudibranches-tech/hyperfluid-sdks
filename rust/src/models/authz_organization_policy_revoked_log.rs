// this file is @generated

/// Audit payload for a guardrail removed by cascade-GC on resource delete.
/// One entry is written per removed guardrail.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuthzOrganizationPolicyRevokedLog {
    /// The removed guardrail's action pattern (e.g. `secret:*` or `*`).
    pub action: String,

    /// Id of the removed guardrail.
    pub policy_id: uuid::Uuid,

    /// The removed guardrail's resource-id pattern (e.g. `team-a/*`).
    pub resource_pattern: String,

    /// Canonical path of the deleted resource (e.g. `team-a` or `team-a/sales-db`).
    pub triggering_resource_path: String,

    /// Resource family whose deletion triggered the cascade (e.g. `harbor`).
    pub triggering_resource_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthzOrganizationPolicyRevokedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        policy_id: uuid::Uuid,
        resource_pattern: impl Into<String>,
        triggering_resource_path: impl Into<String>,
        triggering_resource_type: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            policy_id,
            resource_pattern: resource_pattern.into(),
            triggering_resource_path: triggering_resource_path.into(),
            triggering_resource_type: triggering_resource_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuthzOrganizationPolicyRevokedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("policy_id")?;
        let field_2 = fields.required("resource_pattern")?;
        let field_3 = fields.required("triggering_resource_path")?;
        let field_4 = fields.required("triggering_resource_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            policy_id: field_1,
            resource_pattern: field_2,
            triggering_resource_path: field_3,
            triggering_resource_type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuthzOrganizationPolicyRevokedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("policy_id", &self.policy_id)?;
        out.put("resource_pattern", &self.resource_pattern)?;
        out.put("triggering_resource_path", &self.triggering_resource_path)?;
        out.put("triggering_resource_type", &self.triggering_resource_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuthzOrganizationPolicyRevokedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuthzOrganizationPolicyRevokedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
