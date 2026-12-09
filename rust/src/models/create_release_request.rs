// this file is @generated

/// `POST products/{product_id}/releases`: a release of `main` up to `commit_sha` (default: the
/// head of `main`).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct CreateReleaseRequest {
    pub commit_sha: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateReleaseRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            commit_sha: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `commit_sha`.
    #[must_use]
    pub fn commit_sha(mut self, commit_sha: impl Into<String>) -> Self {
        self.commit_sha = Some(Some(commit_sha.into()));
        self
    }

    /// Sends `commit_sha` as `null`, clearing it.
    #[must_use]
    pub fn clear_commit_sha(mut self) -> Self {
        self.commit_sha = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateReleaseRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("commit_sha")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_sha: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateReleaseRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "commit_sha", &self.commit_sha)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateReleaseRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateReleaseRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
