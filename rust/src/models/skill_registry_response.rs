// this file is @generated
use super::{skill_registry_scope_dto::SkillRegistryScopeDto, skill_response::SkillResponse};

/// A registry with all of its skills — the editor's payload.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SkillRegistryResponse {
    /// Console policy: the create wizard pre-checks this registry. Always
    /// `false` for a platform registry other than the stock essentials one,
    /// which the wizard pre-checks by name.
    pub auto_attach: bool,

    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    pub description: Option<String>,

    pub display_name: Option<String>,

    /// `null` for a platform registry (no DB row; address it by `name`).
    pub id: Option<uuid::Uuid>,

    /// Slug. Immutable once created: it is the CR name and the in-pod mount
    /// directory, so renaming would move every attached workstation's path.
    pub name: String,

    /// `true` for platform registries: they are installed by the chart and no
    /// console call can change them.
    pub read_only: bool,

    /// Bumped on every mutation; stamped onto the projected CR so the operator
    /// can tell a real change from a re-apply.
    pub revision: i64,

    /// `REGISTRY.md` — registry-level instructions merged into the agent's
    /// system context.
    pub root_doc: Option<String>,

    pub scope: SkillRegistryScopeDto,

    pub skills: Vec<SkillResponse>,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillRegistryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auto_attach: bool,
        name: impl Into<String>,
        read_only: bool,
        revision: i64,
        scope: impl Into<SkillRegistryScopeDto>,
        skills: Vec<SkillResponse>,
    ) -> Self {
        Self {
            auto_attach,
            created_at: None,
            description: None,
            display_name: None,
            id: None,
            name: name.into(),
            read_only,
            revision,
            root_doc: None,
            scope: scope.into(),
            skills,
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SkillRegistryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("auto_attach")?;
        let field_1 = fields.optional("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.optional("display_name")?;
        let field_4 = fields.optional("id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("read_only")?;
        let field_7 = fields.required("revision")?;
        let field_8 = fields.optional("root_doc")?;
        let field_9 = fields.required("scope")?;
        let field_10 = fields.required("skills")?;
        let field_11 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            auto_attach: field_0,
            created_at: field_1,
            description: field_2,
            display_name: field_3,
            id: field_4,
            name: field_5,
            read_only: field_6,
            revision: field_7,
            root_doc: field_8,
            scope: field_9,
            skills: field_10,
            updated_at: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SkillRegistryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("auto_attach", &self.auto_attach)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("read_only", &self.read_only)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::put_some(out, "root_doc", &self.root_doc)?;
        out.put("scope", &self.scope)?;
        out.put("skills", &self.skills)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SkillRegistryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SkillRegistryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
