// this file is @generated
use super::skill_registry_scope_dto::SkillRegistryScopeDto;

/// One catalog row: everything the picker needs, no skill bodies.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SkillRegistryCatalogEntry {
    pub auto_attach: bool,

    pub description: Option<String>,

    pub display_name: Option<String>,

    /// Total number of supporting files across the registry's skills (a count,
    /// never content).
    pub file_count: i64,

    /// Whether the registry ships a `REGISTRY.md`.
    pub has_root_doc: bool,

    /// `null` for a platform registry.
    pub id: Option<uuid::Uuid>,

    /// The value to put in a workstation's `skill_registries[].name`.
    pub name: String,

    pub read_only: bool,

    pub revision: i64,

    pub scope: SkillRegistryScopeDto,

    pub skill_count: i64,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillRegistryCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auto_attach: bool,
        file_count: i64,
        has_root_doc: bool,
        name: impl Into<String>,
        read_only: bool,
        revision: i64,
        scope: impl Into<SkillRegistryScopeDto>,
        skill_count: i64,
    ) -> Self {
        Self {
            auto_attach,
            description: None,
            display_name: None,
            file_count,
            has_root_doc,
            id: None,
            name: name.into(),
            read_only,
            revision,
            scope: scope.into(),
            skill_count,
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SkillRegistryCatalogEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("auto_attach")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.optional("display_name")?;
        let field_3 = fields.required("file_count")?;
        let field_4 = fields.required("has_root_doc")?;
        let field_5 = fields.optional("id")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("read_only")?;
        let field_8 = fields.required("revision")?;
        let field_9 = fields.required("scope")?;
        let field_10 = fields.required("skill_count")?;
        let field_11 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            auto_attach: field_0,
            description: field_1,
            display_name: field_2,
            file_count: field_3,
            has_root_doc: field_4,
            id: field_5,
            name: field_6,
            read_only: field_7,
            revision: field_8,
            scope: field_9,
            skill_count: field_10,
            updated_at: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SkillRegistryCatalogEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("auto_attach", &self.auto_attach)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("file_count", &self.file_count)?;
        out.put("has_root_doc", &self.has_root_doc)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("read_only", &self.read_only)?;
        out.put("revision", &self.revision)?;
        out.put("scope", &self.scope)?;
        out.put("skill_count", &self.skill_count)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SkillRegistryCatalogEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SkillRegistryCatalogEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
