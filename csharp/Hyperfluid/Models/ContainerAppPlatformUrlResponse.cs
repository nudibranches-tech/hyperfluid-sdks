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
/// Where the platform serves an app of a given name in a given harbor.
/// </summary>
public sealed partial record ContainerAppPlatformUrlResponse
{
    /// <summary>
    /// The hostname under the platform apps base domain. <c>None</c> when the
    /// platform has not published its apps base domain to the console: the app
    /// still gets a platform route, but its name is only known once the
    /// operator reports it in <c>status.endpoint</c>.
    /// </summary>
    [JsonPropertyName("fqdn")]
    public string? Fqdn { get; init; }

    /// <summary>
    /// The <c>spec.network.host</c> label the app would be created with.
    /// </summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>
    /// <c>https://&lt;fqdn&gt;</c> — the URL the app answers on with no custom domain.
    /// <c>None</c> iff <c>fqdn</c> is.
    /// </summary>
    [JsonPropertyName("url")]
    public string? Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppPlatformUrlResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Fqdn, other.Fqdn)
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
