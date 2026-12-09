// this file is @generated
use super::{
    change_status::ChangeStatus, place_app_view::PlaceAppView,
    place_resource_view::PlaceResourceView, preview_power_view::PreviewPowerView,
};

/// A Preview as the Deployments tab and the Change header list it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewEntry {
    /// The app's name: `<slug>-c<n>`.
    pub app_slug: String,

    /// Every app it runs, one per part; empty for a Preview of before parts, whose one app is
    /// `container_app_id`.
    pub apps: Option<Vec<PlaceAppView>>,

    /// The Build the Preview runs.
    pub build_id: Option<uuid::Uuid>,

    /// The caller may press Start now.
    pub can_start: bool,

    /// The caller may press Stop now.
    pub can_stop: bool,

    pub change_id: uuid::Uuid,

    pub change_status: ChangeStatus,

    /// The container app that serves it (its page in Container apps).
    pub container_app_id: Option<uuid::Uuid>,

    pub number: i32,

    /// Its own infrastructure (Postgres, buckets), from the ledger; empty for a Preview without
    /// any.
    pub resources: Option<Vec<PlaceResourceView>>,

    pub state: PreviewPowerView,

    pub title: String,

    pub url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        app_slug: impl Into<String>,
        can_start: bool,
        can_stop: bool,
        change_id: uuid::Uuid,
        change_status: impl Into<ChangeStatus>,
        number: i32,
        state: PreviewPowerView,
        title: impl Into<String>,
    ) -> Self {
        Self {
            app_slug: app_slug.into(),
            apps: None,
            build_id: None,
            can_start,
            can_stop,
            change_id,
            change_status: change_status.into(),
            container_app_id: None,
            number,
            resources: None,
            state,
            title: title.into(),
            url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("app_slug")?;
        let field_1 = fields.optional("apps")?;
        let field_2 = fields.optional("build_id")?;
        let field_3 = fields.required("can_start")?;
        let field_4 = fields.required("can_stop")?;
        let field_5 = fields.required("change_id")?;
        let field_6 = fields.required("change_status")?;
        let field_7 = fields.optional("container_app_id")?;
        let field_8 = fields.required("number")?;
        let field_9 = fields.optional("resources")?;
        let field_10 = fields.required("state")?;
        let field_11 = fields.required("title")?;
        let field_12 = fields.optional("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_slug: field_0,
            apps: field_1,
            build_id: field_2,
            can_start: field_3,
            can_stop: field_4,
            change_id: field_5,
            change_status: field_6,
            container_app_id: field_7,
            number: field_8,
            resources: field_9,
            state: field_10,
            title: field_11,
            url: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("app_slug", &self.app_slug)?;
        crate::models::codec::put_some(out, "apps", &self.apps)?;
        crate::models::codec::put_some(out, "build_id", &self.build_id)?;
        out.put("can_start", &self.can_start)?;
        out.put("can_stop", &self.can_stop)?;
        out.put("change_id", &self.change_id)?;
        out.put("change_status", &self.change_status)?;
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        out.put("number", &self.number)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        out.put("state", &self.state)?;
        out.put("title", &self.title)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
