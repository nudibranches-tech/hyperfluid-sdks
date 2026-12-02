// this file is @generated
use super::argocd_project_warning::ArgocdProjectWarning;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdConnectionSummary {
    pub host: String,

    pub project: String,

    pub project_warnings: Vec<ArgocdProjectWarning>,

    pub ui_base_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdConnectionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        host: impl Into<String>,
        project: impl Into<String>,
        project_warnings: Vec<ArgocdProjectWarning>,
        ui_base_url: impl Into<String>,
    ) -> Self {
        Self {
            host: host.into(),
            project: project.into(),
            project_warnings,
            ui_base_url: ui_base_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdConnectionSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("host")?;
        let field_1 = fields.required("project")?;
        let field_2 = fields.required("project_warnings")?;
        let field_3 = fields.required("ui_base_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            host: field_0,
            project: field_1,
            project_warnings: field_2,
            ui_base_url: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdConnectionSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("host", &self.host)?;
        out.put("project", &self.project)?;
        out.put("project_warnings", &self.project_warnings)?;
        out.put("ui_base_url", &self.ui_base_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdConnectionSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdConnectionSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
