// this file is @generated

/// One catalog repository entry, already filtered to a project the caller can
/// pull from.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogRepositoryResponse {
    /// The `<harbor-slug>` segment (the harbor this repo lives under).
    pub harbor: String,

    /// The `<image>` segment (the repo name within the project).
    pub image: String,

    /// The `<project-name>` segment (the logical project this repo lives under).
    pub project: String,

    /// Full repository path `<harbor-slug>/<project-name>/<image>` (the org is
    /// in the registry Host, not the path — ADR-0014 §Scoping amendment).
    pub repository: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor: impl Into<String>,
        image: impl Into<String>,
        project: impl Into<String>,
        repository: impl Into<String>,
    ) -> Self {
        Self {
            harbor: harbor.into(),
            image: image.into(),
            project: project.into(),
            repository: repository.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CatalogRepositoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor")?;
        let field_1 = fields.required("image")?;
        let field_2 = fields.required("project")?;
        let field_3 = fields.required("repository")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor: field_0,
            image: field_1,
            project: field_2,
            repository: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogRepositoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor", &self.harbor)?;
        out.put("image", &self.image)?;
        out.put("project", &self.project)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogRepositoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogRepositoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
