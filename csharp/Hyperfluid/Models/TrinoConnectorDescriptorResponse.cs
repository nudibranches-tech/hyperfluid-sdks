// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One connector the platform can provision from user-supplied credentials.
/// </summary>
public sealed partial record TrinoConnectorDescriptorResponse
{
    /// <summary>The <c>catalog_kind</c> property.</summary>
    [JsonPropertyName("catalog_kind")]
    public DataDockCatalogKind? CatalogKind { get; init; }

    /// <summary>
    /// The Trino connector id — <c>mysql</c>, <c>postgresql</c>, … Also the <c>kind</c>
    /// string a catalog reports, and the URL segment of its detail page.
    /// </summary>
    [JsonPropertyName("connector_kind")]
    public required string ConnectorKind { get; init; }

    /// <summary>
    /// The documentation page these property names were read off, for the
    /// Trino version actually deployed.
    /// </summary>
    [JsonPropertyName("docs_url")]
    public required string DocsUrl { get; init; }

    /// <summary>
    /// Coarse grouping for the connector picker: <c>jdbc</c>, <c>lakehouse</c>,
    /// <c>nosql</c>, <c>streaming</c>.
    /// </summary>
    [JsonPropertyName("family")]
    public required string Family { get; init; }

    /// <summary>
    /// JSON Schema of the credential bundle, in the shape the console's
    /// existing schema-driven form renderer consumes: <c>{properties, required}</c>
    /// with <c>title</c>, <c>description</c>, <c>default</c> and <c>format</c> per property.
    /// </summary>
    /// <remarks>
    /// <c>format: "password"</c> marks a value that must be entered masked and
    /// never rendered back; <c>format: "textarea"</c> a multi-line one.
    /// </remarks>
    [JsonPropertyName("params_schema")]
    public required JsonNode ParamsSchema { get; init; }

    /// <summary>
    /// Whether this connector can also be backed by a Hyperfluid-managed
    /// instance instead of user-supplied credentials. True only for
    /// <c>postgresql</c> today (the DBaaS viewer-user path).
    /// </summary>
    /// <remarks>
    /// The console offers a managed/external choice from this, rather than
    /// from a hardcoded <c>kind === "Postgresql"</c>: with the literal, the next
    /// connector added by epic #3559 would open on a "Managed instance" tab
    /// that renders nothing.
    /// </remarks>
    [JsonPropertyName("supports_managed_credentials")]
    public required bool SupportsManagedCredentials { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoConnectorDescriptorResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CatalogKind, other.CatalogKind)
        && global::Hyperfluid.Equality.Equal(ConnectorKind, other.ConnectorKind)
        && global::Hyperfluid.Equality.Equal(DocsUrl, other.DocsUrl)
        && global::Hyperfluid.Equality.Equal(Family, other.Family)
        && global::Hyperfluid.Equality.Equal(ParamsSchema, other.ParamsSchema)
        && global::Hyperfluid.Equality.Equal(SupportsManagedCredentials, other.SupportsManagedCredentials)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CatalogKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(DocsUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Family));
        hash.Add(global::Hyperfluid.Equality.Hash(ParamsSchema));
        hash.Add(global::Hyperfluid.Equality.Hash(SupportsManagedCredentials));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
