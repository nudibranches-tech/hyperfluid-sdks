// this file is @generated
use super::condition::Condition;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateOrganizationPolicyRequestBody {
    /// Action pattern the guardrail governs: exact (`secret:read`) or `<type>:*`
    /// wildcard (`secret:*`). The resource family is derived from its prefix.
    pub action: String,

    pub description: Option<Option<String>>,

    /// Conditions that must ALL hold for access; otherwise the guardrail denies.
    /// Keys include the principal's `role`, RLS attributes, and request context.
    pub requirements: Option<Vec<Condition>>,

    /// Resource id pattern within the family: exact, ancestor folder, or a
    /// `*`-suffixed wildcard (e.g. `prod/asia/*`).
    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateOrganizationPolicyRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<String>, resource_id: impl Into<String>) -> Self {
        Self {
            action: action.into(),
            description: None,
            requirements: None,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `requirements`.
    #[must_use]
    pub fn requirements(mut self, requirements: impl Into<Vec<Condition>>) -> Self {
        self.requirements = Some(requirements.into());
        self
    }
}

impl crate::models::codec::Decode for CreateOrganizationPolicyRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.optional("requirements")?;
        let field_3 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            description: field_1,
            requirements: field_2,
            resource_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateOrganizationPolicyRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "requirements", &self.requirements)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateOrganizationPolicyRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateOrganizationPolicyRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
