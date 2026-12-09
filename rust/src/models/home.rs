// this file is @generated
use super::{
    catalog_settings::CatalogSettings, node::Node, product_summary::ProductSummary, team::Team,
};

/// What `GET home` returns: the caller's teams and everything of the catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Home {
    /// The caller may change the settings, the AI model among them: "Configure a model" is offered
    /// to them, and a short note to everyone else. The service leaves it unset, the route sets it.
    pub can_change_settings: bool,

    /// The caller may create a team: "Create the team for this product" is offered, else a caller
    /// in no team is told to ask an administrator.
    pub can_create_team: bool,

    /// Every group, product and part, by name.
    pub nodes: Vec<Node>,

    pub products: Vec<ProductSummary>,

    pub settings: CatalogSettings,

    /// The caller may change the settings, is the only member of the organization, and the catalog
    /// has no product yet: the New product form suggests the Solo preset. Never set once the
    /// preset is Solo. The service leaves it unset: the route sets it, because it costs a read of
    /// the organization's members that [`Home::solo_candidate`] spares every other visit.
    pub suggest_solo: bool,

    pub teams: Vec<Team>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Home {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_change_settings: bool,
        can_create_team: bool,
        nodes: Vec<Node>,
        products: Vec<ProductSummary>,
        settings: CatalogSettings,
        suggest_solo: bool,
        teams: Vec<Team>,
    ) -> Self {
        Self {
            can_change_settings,
            can_create_team,
            nodes,
            products,
            settings,
            suggest_solo,
            teams,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Home {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_change_settings")?;
        let field_1 = fields.required("can_create_team")?;
        let field_2 = fields.required("nodes")?;
        let field_3 = fields.required("products")?;
        let field_4 = fields.required("settings")?;
        let field_5 = fields.required("suggest_solo")?;
        let field_6 = fields.required("teams")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_change_settings: field_0,
            can_create_team: field_1,
            nodes: field_2,
            products: field_3,
            settings: field_4,
            suggest_solo: field_5,
            teams: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Home {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_change_settings", &self.can_change_settings)?;
        out.put("can_create_team", &self.can_create_team)?;
        out.put("nodes", &self.nodes)?;
        out.put("products", &self.products)?;
        out.put("settings", &self.settings)?;
        out.put("suggest_solo", &self.suggest_solo)?;
        out.put("teams", &self.teams)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Home {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Home {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
