// this file is @generated
use super::{
    arch_database::ArchDatabase, arch_link::ArchLink, arch_part::ArchPart,
    arch_resource::ArchResource, arch_volume::ArchVolume, migration_file::MigrationFile,
};

/// The architecture at one commit.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchitectureFacts {
    pub commit_sha: String,

    pub databases: Vec<ArchDatabase>,

    /// What could not be read: shown, never a reason to hide the rest.
    pub issues: Vec<String>,

    pub links: Vec<ArchLink>,

    /// Every migration file, in the order the app applies them.
    pub migrations: Vec<MigrationFile>,

    pub parts: Vec<ArchPart>,

    pub resources: Vec<ArchResource>,

    pub volumes: Vec<ArchVolume>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchitectureFacts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        commit_sha: impl Into<String>,
        databases: Vec<ArchDatabase>,
        issues: Vec<String>,
        links: Vec<ArchLink>,
        migrations: Vec<MigrationFile>,
        parts: Vec<ArchPart>,
        resources: Vec<ArchResource>,
        volumes: Vec<ArchVolume>,
    ) -> Self {
        Self {
            commit_sha: commit_sha.into(),
            databases,
            issues,
            links,
            migrations,
            parts,
            resources,
            volumes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchitectureFacts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("commit_sha")?;
        let field_1 = fields.required("databases")?;
        let field_2 = fields.required("issues")?;
        let field_3 = fields.required("links")?;
        let field_4 = fields.required("migrations")?;
        let field_5 = fields.required("parts")?;
        let field_6 = fields.required("resources")?;
        let field_7 = fields.required("volumes")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_sha: field_0,
            databases: field_1,
            issues: field_2,
            links: field_3,
            migrations: field_4,
            parts: field_5,
            resources: field_6,
            volumes: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchitectureFacts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("commit_sha", &self.commit_sha)?;
        out.put("databases", &self.databases)?;
        out.put("issues", &self.issues)?;
        out.put("links", &self.links)?;
        out.put("migrations", &self.migrations)?;
        out.put("parts", &self.parts)?;
        out.put("resources", &self.resources)?;
        out.put("volumes", &self.volumes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchitectureFacts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchitectureFacts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
