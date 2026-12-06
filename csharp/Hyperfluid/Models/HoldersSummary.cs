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
/// Who already holds what is asked on the scope.
/// </summary>
public sealed partial record HoldersSummary
{
    /// <summary>
    /// Members holding it only through a grant of their own.
    /// </summary>
    [JsonPropertyName("direct")]
    public required int Direct { get; init; }

    /// <summary>
    /// Their names, only for a viewer who holds <c>grant:read</c> on the scope.
    /// </summary>
    [JsonPropertyName("names")]
    public IReadOnlyList<PersonName>? Names { get; init; }

    /// <summary>
    /// Members holding it only through a group.
    /// </summary>
    [JsonPropertyName("via_group")]
    public required int ViaGroup { get; init; }

    /// <summary>
    /// Members holding it through a role binding (an organization-wide role
    /// included), each counted once.
    /// </summary>
    [JsonPropertyName("via_role")]
    public required int ViaRole { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HoldersSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Direct, other.Direct)
        && global::Hyperfluid.Equality.Equal(Names, other.Names)
        && global::Hyperfluid.Equality.Equal(ViaGroup, other.ViaGroup)
        && global::Hyperfluid.Equality.Equal(ViaRole, other.ViaRole)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Direct));
        hash.Add(global::Hyperfluid.Equality.Hash(Names));
        hash.Add(global::Hyperfluid.Equality.Hash(ViaGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(ViaRole));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
