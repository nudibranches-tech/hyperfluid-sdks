// this file is @generated
use super::argocd_connection_action::ArgocdConnectionAction;

/// The organization admin created, changed or removed the Argo CD connection.
/// `resource_id` is the organization id.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdConnectionChangedLog {
    /// Open pause and revision records the request closed as `abandoned`.
    pub abandoned_records: i32,

    pub action: ArgocdConnectionAction,

    /// The caller's validated Keycloak subject.
    pub actor: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub project: String,

    pub resource_id: String,

    /// Whether the request carried a new token (never the token itself).
    pub token_rotated: bool,

    /// Host (and port) of the Argo CD URL, nothing else of it.
    pub url_host: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdConnectionChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        abandoned_records: i32,
        action: impl Into<ArgocdConnectionAction>,
        actor: uuid::Uuid,
        organization_id: uuid::Uuid,
        project: impl Into<String>,
        resource_id: impl Into<String>,
        token_rotated: bool,
        url_host: impl Into<String>,
    ) -> Self {
        Self {
            abandoned_records,
            action: action.into(),
            actor,
            organization_id,
            project: project.into(),
            resource_id: resource_id.into(),
            token_rotated,
            url_host: url_host.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdConnectionChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("abandoned_records")?;
        let field_1 = fields.required("action")?;
        let field_2 = fields.required("actor")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.required("project")?;
        let field_5 = fields.required("resource_id")?;
        let field_6 = fields.required("token_rotated")?;
        let field_7 = fields.required("url_host")?;
        let rest = fields.rest()?;
        Ok(Self {
            abandoned_records: field_0,
            action: field_1,
            actor: field_2,
            organization_id: field_3,
            project: field_4,
            resource_id: field_5,
            token_rotated: field_6,
            url_host: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdConnectionChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("abandoned_records", &self.abandoned_records)?;
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("project", &self.project)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("token_rotated", &self.token_rotated)?;
        out.put("url_host", &self.url_host)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdConnectionChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdConnectionChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
