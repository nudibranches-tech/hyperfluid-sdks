// this file is @generated
use super::{
    attention_item::AttentionItem, environment::Environment, kind_count::KindCount,
    recent_item::RecentItem,
};

/// What the org home shows, for the calling member only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgHomeResponse {
    /// Failing, or in progress for over 30 minutes: counted from creation while a resource created in the last 24 hours is still being created, otherwise from the phase start where the kind records one; failing first, then the most recent phase, at most 20.
    pub attention: Vec<AttentionItem>,

    /// Every resource that is failing or in progress too long, not capped at the 20 listed.
    pub attention_total: i64,

    pub counts: Vec<KindCount>,

    /// Resources created in the last 7 days.
    pub created_this_week: i64,

    /// The environments the caller may read.
    pub environments: Vec<Environment>,

    /// Whether the organization has any environment at all, readable or not.
    pub organization_has_environments: bool,

    /// Created in the last 7 days, newest first, at most 10.
    pub recent: Vec<RecentItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgHomeResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attention: Vec<AttentionItem>,
        attention_total: i64,
        counts: Vec<KindCount>,
        created_this_week: i64,
        environments: Vec<Environment>,
        organization_has_environments: bool,
        recent: Vec<RecentItem>,
    ) -> Self {
        Self {
            attention,
            attention_total,
            counts,
            created_this_week,
            environments,
            organization_has_environments,
            recent,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgHomeResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attention")?;
        let field_1 = fields.required("attention_total")?;
        let field_2 = fields.required("counts")?;
        let field_3 = fields.required("created_this_week")?;
        let field_4 = fields.required("environments")?;
        let field_5 = fields.required("organization_has_environments")?;
        let field_6 = fields.required("recent")?;
        let rest = fields.rest()?;
        Ok(Self {
            attention: field_0,
            attention_total: field_1,
            counts: field_2,
            created_this_week: field_3,
            environments: field_4,
            organization_has_environments: field_5,
            recent: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgHomeResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attention", &self.attention)?;
        out.put("attention_total", &self.attention_total)?;
        out.put("counts", &self.counts)?;
        out.put("created_this_week", &self.created_this_week)?;
        out.put("environments", &self.environments)?;
        out.put(
            "organization_has_environments",
            &self.organization_has_environments,
        )?;
        out.put("recent", &self.recent)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgHomeResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgHomeResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
