// this file is @generated
use super::workstation_repository_response::WorkstationRepositoryResponse;

/// Result of adding a repository to a workstation.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AddWorkstationRepositoryResponse {
    /// Whether the repository was cloned into the running pod straight away.
    /// `false` means the workstation was not running (or the clone failed, e.g.
    /// egress down) — the declared state is saved either way and the entrypoint
    /// clones it on the pod's next start.
    pub cloned: bool,

    /// Clone failure detail when `cloned` is false and the pod was reachable.
    pub message: Option<String>,

    pub repository: WorkstationRepositoryResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddWorkstationRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cloned: bool, repository: WorkstationRepositoryResponse) -> Self {
        Self {
            cloned,
            message: None,
            repository,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AddWorkstationRepositoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cloned")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("repository")?;
        let rest = fields.rest()?;
        Ok(Self {
            cloned: field_0,
            message: field_1,
            repository: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AddWorkstationRepositoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cloned", &self.cloned)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AddWorkstationRepositoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AddWorkstationRepositoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
