// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateDataDockInternetExposureRequestBody {
    /// `false` prunes the public Trino Ingress: the URL the console and
    /// `hfctl data-docks connect` hand out is cleared on the operator's next
    /// reconcile, and native clients (JDBC, DBeaver, the Trino CLI) can no
    /// longer reach the coordinator from outside the cluster — Bifrost and every
    /// in-cluster consumer are unaffected, they use the Service address. `true`
    /// restores it.
    pub expose_to_internet: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockInternetExposureRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expose_to_internet: bool) -> Self {
        Self {
            expose_to_internet,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateDataDockInternetExposureRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("expose_to_internet")?;
        let rest = fields.rest()?;
        Ok(Self {
            expose_to_internet: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateDataDockInternetExposureRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("expose_to_internet", &self.expose_to_internet)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateDataDockInternetExposureRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateDataDockInternetExposureRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
