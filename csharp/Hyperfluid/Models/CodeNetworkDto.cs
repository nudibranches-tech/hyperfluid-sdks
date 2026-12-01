// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeNetworkDto</c> object.</summary>
public sealed partial record CodeNetworkDto
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public CodeNetworkAccessDto? Access { get; init; }

    /// <summary>The <c>allowed_domains</c> property.</summary>
    [JsonPropertyName("allowed_domains")]
    public IReadOnlyList<string>? AllowedDomains { get; init; }

    /// <summary>
    /// <c>limited</c> only; absent = on.
    /// </summary>
    [JsonPropertyName("package_managers")]
    public bool? PackageManagers { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeNetworkDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(AllowedDomains, other.AllowedDomains)
        && global::Hyperfluid.Equality.Equal(PackageManagers, other.PackageManagers)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedDomains));
        hash.Add(global::Hyperfluid.Equality.Hash(PackageManagers));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
