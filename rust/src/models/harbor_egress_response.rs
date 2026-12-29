// this file is @generated
use super::{
    egress_level_report_dto::EgressLevelReportDto, egress_list_dto::EgressListDto,
    harbor_egress_entry_dto::HarborEgressEntryDto, level_item_dto::LevelItemDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborEgressResponse {
    pub follows_organization: bool,

    pub items: Vec<LevelItemDto>,

    /// The list it names does not exist: the environment holds nothing.
    pub list_missing: bool,

    /// The environment's own list, when it keeps one.
    pub list_name: Option<String>,

    /// The attachable lists (never the environment's own list).
    pub lists: Vec<EgressListDto>,

    /// Entries of the environment's own list the organization does not hold.
    pub not_covered: Vec<HarborEgressEntryDto>,

    pub report: EgressLevelReportDto,

    /// The version of the environment's own list as read, when it keeps
    /// one. Give it back as `resource_version` on the level write (409
    /// `concurrent_write` when the list changed since).
    pub resource_version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborEgressResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        follows_organization: bool,
        items: Vec<LevelItemDto>,
        list_missing: bool,
        lists: Vec<EgressListDto>,
        not_covered: Vec<HarborEgressEntryDto>,
        report: EgressLevelReportDto,
    ) -> Self {
        Self {
            follows_organization,
            items,
            list_missing,
            list_name: None,
            lists,
            not_covered,
            report,
            resource_version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborEgressResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("follows_organization")?;
        let field_1 = fields.required("items")?;
        let field_2 = fields.required("list_missing")?;
        let field_3 = fields.optional("list_name")?;
        let field_4 = fields.required("lists")?;
        let field_5 = fields.required("not_covered")?;
        let field_6 = fields.required("report")?;
        let field_7 = fields.optional("resource_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            follows_organization: field_0,
            items: field_1,
            list_missing: field_2,
            list_name: field_3,
            lists: field_4,
            not_covered: field_5,
            report: field_6,
            resource_version: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborEgressResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("follows_organization", &self.follows_organization)?;
        out.put("items", &self.items)?;
        out.put("list_missing", &self.list_missing)?;
        crate::models::codec::put_some(out, "list_name", &self.list_name)?;
        out.put("lists", &self.lists)?;
        out.put("not_covered", &self.not_covered)?;
        out.put("report", &self.report)?;
        crate::models::codec::put_some(out, "resource_version", &self.resource_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborEgressResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborEgressResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
