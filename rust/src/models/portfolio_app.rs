// this file is @generated
use super::{
    app_health::AppHealth, pinned_release::PinnedRelease, portfolio_waiting::PortfolioWaiting,
    team::Team, ygg_resource_kind::YggResourceKind,
};

/// One app of the catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PortfolioApp {
    /// Some work is in progress: a draft, a version in review, or an applied one not in use yet.
    pub changing: bool,

    /// The version in use has a part exposed on its public route, so reachable from outside the
    /// organization; absent when nothing is in use.
    pub exposed: Option<bool>,

    pub health: AppHealth,

    pub in_use: Option<PinnedRelease>,

    /// What the AI models of the version in use are for (`chat`, `ocr`...), each once.
    pub model_purposes: Vec<String>,

    pub name: String,

    pub owner: Option<Team>,

    pub product_id: uuid::Uuid,

    pub slug: String,

    /// Part of the app's state could not be read (its next step, or its version in use): the
    /// row shows what was read.
    pub unread: bool,

    /// The kinds of resource the version in use has, each once.
    pub uses: Vec<YggResourceKind>,

    pub waiting: Option<PortfolioWaiting>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PortfolioApp {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changing: bool,
        health: AppHealth,
        model_purposes: Vec<String>,
        name: impl Into<String>,
        product_id: uuid::Uuid,
        slug: impl Into<String>,
        unread: bool,
        uses: Vec<YggResourceKind>,
    ) -> Self {
        Self {
            changing,
            exposed: None,
            health,
            in_use: None,
            model_purposes,
            name: name.into(),
            owner: None,
            product_id,
            slug: slug.into(),
            unread,
            uses,
            waiting: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PortfolioApp {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changing")?;
        let field_1 = fields.optional("exposed")?;
        let field_2 = fields.required("health")?;
        let field_3 = fields.optional("in_use")?;
        let field_4 = fields.required("model_purposes")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("owner")?;
        let field_7 = fields.required("product_id")?;
        let field_8 = fields.required("slug")?;
        let field_9 = fields.required("unread")?;
        let field_10 = fields.required("uses")?;
        let field_11 = fields.optional("waiting")?;
        let rest = fields.rest()?;
        Ok(Self {
            changing: field_0,
            exposed: field_1,
            health: field_2,
            in_use: field_3,
            model_purposes: field_4,
            name: field_5,
            owner: field_6,
            product_id: field_7,
            slug: field_8,
            unread: field_9,
            uses: field_10,
            waiting: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PortfolioApp {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changing", &self.changing)?;
        crate::models::codec::put_some(out, "exposed", &self.exposed)?;
        out.put("health", &self.health)?;
        crate::models::codec::put_some(out, "in_use", &self.in_use)?;
        out.put("model_purposes", &self.model_purposes)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "owner", &self.owner)?;
        out.put("product_id", &self.product_id)?;
        out.put("slug", &self.slug)?;
        out.put("unread", &self.unread)?;
        out.put("uses", &self.uses)?;
        crate::models::codec::put_some(out, "waiting", &self.waiting)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PortfolioApp {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PortfolioApp {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
