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
/// Bifrost connection endpoints, resolved from the console's configured Bifrost
/// addresses (the external REST URL and pgwire endpoint).
/// </summary>
public sealed partial record BifrostInfoResponse
{
    /// <summary>
    /// GraphQL URL template — substitute a DataDock id for <c>{data_dock_id}</c>.
    /// </summary>
    [JsonPropertyName("graphql_url_template")]
    public required string GraphqlUrlTemplate { get; init; }

    /// <summary>
    /// PostgreSQL wire-protocol endpoint as <c>host:port</c>.
    /// </summary>
    [JsonPropertyName("pgwire_endpoint")]
    public required string PgwireEndpoint { get; init; }

    /// <summary>
    /// REST / OpenAPI base URL (e.g. <c>https://bifrost.example.com</c>).
    /// </summary>
    [JsonPropertyName("rest_url")]
    public required string RestUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BifrostInfoResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GraphqlUrlTemplate, other.GraphqlUrlTemplate)
        && global::Hyperfluid.Equality.Equal(PgwireEndpoint, other.PgwireEndpoint)
        && global::Hyperfluid.Equality.Equal(RestUrl, other.RestUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GraphqlUrlTemplate));
        hash.Add(global::Hyperfluid.Equality.Hash(PgwireEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(RestUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
