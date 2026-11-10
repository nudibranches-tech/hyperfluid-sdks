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
/// One install-time custom domain and the public app that serves it.
/// </summary>
public sealed partial record AppInstanceCustomDomain
{
    /// <summary>
    /// Template component name of a public ContainerApp (one declaring
    /// <c>network.host</c>).
    /// </summary>
    [JsonPropertyName("component")]
    public required string Component { get; init; }

    /// <summary>
    /// FQDN the org has verified, e.g. <c>git.acme.com</c>.
    /// </summary>
    [JsonPropertyName("fqdn")]
    public required string Fqdn { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AppInstanceCustomDomain? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Component, other.Component)
        && global::Hyperfluid.Equality.Equal(Fqdn, other.Fqdn)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Component));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
