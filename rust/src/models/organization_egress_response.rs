// this file is @generated
use super::{
    egress_level_report_dto::EgressLevelReportDto, egress_offer_dto::EgressOfferDto,
    egress_opening_dto::EgressOpeningDto, egress_required_rule_dto::EgressRequiredRuleDto,
    level_item_dto::LevelItemDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationEgressResponse {
    /// Applied rules an environment with its own list dropped: `"<environment slug>: <destination>"`.
    pub dropped_applied: Vec<String>,

    pub follows_platform: bool,

    pub items: Vec<LevelItemDto>,

    /// The list it names does not exist: the organization holds nothing.
    pub list_missing: bool,

    /// The organization's own list, when it keeps one.
    pub list_name: Option<String>,

    /// Empty when following the platform.
    pub offers: Vec<EgressOfferDto>,

    /// What the platform opened for this organization alone.
    pub openings: Vec<EgressOpeningDto>,

    pub report: EgressLevelReportDto,

    /// What every workload of the organization reaches, whatever the lists.
    pub required: Vec<EgressRequiredRuleDto>,

    /// The version of the organization's own list as read, when it keeps
    /// one. Give it back as `resource_version` on the level write: a list
    /// that changed since (an entry a reviewer accepted) is not overwritten
    /// (409 `concurrent_write`).
    pub resource_version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationEgressResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dropped_applied: Vec<String>,
        follows_platform: bool,
        items: Vec<LevelItemDto>,
        list_missing: bool,
        offers: Vec<EgressOfferDto>,
        openings: Vec<EgressOpeningDto>,
        report: EgressLevelReportDto,
        required: Vec<EgressRequiredRuleDto>,
    ) -> Self {
        Self {
            dropped_applied,
            follows_platform,
            items,
            list_missing,
            list_name: None,
            offers,
            openings,
            report,
            required,
            resource_version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationEgressResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dropped_applied")?;
        let field_1 = fields.required("follows_platform")?;
        let field_2 = fields.required("items")?;
        let field_3 = fields.required("list_missing")?;
        let field_4 = fields.optional("list_name")?;
        let field_5 = fields.required("offers")?;
        let field_6 = fields.required("openings")?;
        let field_7 = fields.required("report")?;
        let field_8 = fields.required("required")?;
        let field_9 = fields.optional("resource_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            dropped_applied: field_0,
            follows_platform: field_1,
            items: field_2,
            list_missing: field_3,
            list_name: field_4,
            offers: field_5,
            openings: field_6,
            report: field_7,
            required: field_8,
            resource_version: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationEgressResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dropped_applied", &self.dropped_applied)?;
        out.put("follows_platform", &self.follows_platform)?;
        out.put("items", &self.items)?;
        out.put("list_missing", &self.list_missing)?;
        crate::models::codec::put_some(out, "list_name", &self.list_name)?;
        out.put("offers", &self.offers)?;
        out.put("openings", &self.openings)?;
        out.put("report", &self.report)?;
        out.put("required", &self.required)?;
        crate::models::codec::put_some(out, "resource_version", &self.resource_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationEgressResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationEgressResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
