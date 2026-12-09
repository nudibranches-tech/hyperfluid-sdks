// this file is @generated
use super::{
    access_facts::AccessFacts, check_run::CheckRun, decommission_view::DecommissionView,
    environment_harbor::EnvironmentHarbor, environment_kind::EnvironmentKind,
    observation::Observation, pin_plan::PinPlan, place_app_view::PlaceAppView,
    place_resource_view::PlaceResourceView, release_summary::ReleaseSummary,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnvironmentView {
    pub access: Option<AccessFacts>,

    /// Every app it runs, one per part; empty before a pin of a multi-part release, where
    /// `container_app_id` is its only app.
    pub apps: Option<Vec<PlaceAppView>>,

    pub checks: Option<CheckRun>,

    pub container_app_id: Option<uuid::Uuid>,

    pub decommission: Option<DecommissionView>,

    /// The Examples of the Spec version the pinned release is made of: a check run reads as "N of
    /// M checked" against it. Absent when nothing is pinned.
    pub examples: Option<i32>,

    pub harbor: Option<EnvironmentHarbor>,

    pub kind: EnvironmentKind,

    pub observation: Observation,

    pub pinned: Option<ReleaseSummary>,

    pub pinned_at: Option<chrono::DateTime<chrono::Utc>>,

    pub pinned_by: Option<uuid::Uuid>,

    pub plan: Option<PinPlan>,

    /// Its infrastructure (Postgres, buckets), from the ledger.
    pub resources: Option<Vec<PlaceResourceView>>,

    /// The release hash the reviewer saw when this release went to Production.
    pub reviewed_hash: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<EnvironmentKind>, observation: Observation) -> Self {
        Self {
            access: None,
            apps: None,
            checks: None,
            container_app_id: None,
            decommission: None,
            examples: None,
            harbor: None,
            kind: kind.into(),
            observation,
            pinned: None,
            pinned_at: None,
            pinned_by: None,
            plan: None,
            resources: None,
            reviewed_hash: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EnvironmentView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access")?;
        let field_1 = fields.optional("apps")?;
        let field_2 = fields.optional("checks")?;
        let field_3 = fields.optional("container_app_id")?;
        let field_4 = fields.optional("decommission")?;
        let field_5 = fields.optional("examples")?;
        let field_6 = fields.optional("harbor")?;
        let field_7 = fields.required("kind")?;
        let field_8 = fields.required("observation")?;
        let field_9 = fields.optional("pinned")?;
        let field_10 = fields.optional("pinned_at")?;
        let field_11 = fields.optional("pinned_by")?;
        let field_12 = fields.optional("plan")?;
        let field_13 = fields.optional("resources")?;
        let field_14 = fields.optional("reviewed_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            apps: field_1,
            checks: field_2,
            container_app_id: field_3,
            decommission: field_4,
            examples: field_5,
            harbor: field_6,
            kind: field_7,
            observation: field_8,
            pinned: field_9,
            pinned_at: field_10,
            pinned_by: field_11,
            plan: field_12,
            resources: field_13,
            reviewed_hash: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        crate::models::codec::put_some(out, "apps", &self.apps)?;
        crate::models::codec::put_some(out, "checks", &self.checks)?;
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        crate::models::codec::put_some(out, "decommission", &self.decommission)?;
        crate::models::codec::put_some(out, "examples", &self.examples)?;
        crate::models::codec::put_some(out, "harbor", &self.harbor)?;
        out.put("kind", &self.kind)?;
        out.put("observation", &self.observation)?;
        crate::models::codec::put_some(out, "pinned", &self.pinned)?;
        crate::models::codec::put_some(out, "pinned_at", &self.pinned_at)?;
        crate::models::codec::put_some(out, "pinned_by", &self.pinned_by)?;
        crate::models::codec::put_some(out, "plan", &self.plan)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        crate::models::codec::put_some(out, "reviewed_hash", &self.reviewed_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
