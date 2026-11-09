// this file is @generated
use super::session_workspace_request::SessionWorkspaceRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateSessionRequest {
    /// Id of a `CatalogItem` returned from the catalog endpoint.
    pub catalog_id: String,

    pub workspace: Option<Option<SessionWorkspaceRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSessionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_id: impl Into<String>) -> Self {
        Self {
            catalog_id: catalog_id.into(),
            workspace: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `workspace`.
    #[must_use]
    pub fn workspace(mut self, workspace: impl Into<SessionWorkspaceRequest>) -> Self {
        self.workspace = Some(Some(workspace.into()));
        self
    }

    /// Sends `workspace` as `null`, clearing it.
    #[must_use]
    pub fn clear_workspace(mut self) -> Self {
        self.workspace = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateSessionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_id")?;
        let field_1 = fields.nullable("workspace")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_id: field_0,
            workspace: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSessionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_id", &self.catalog_id)?;
        crate::models::codec::put_some(out, "workspace", &self.workspace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSessionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSessionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
