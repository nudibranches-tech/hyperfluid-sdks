// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateEgressListRequest</c> object.</summary>
public sealed partial record CreateEgressListRequest
{
    /// <summary>
    /// Accept, in the same call, every item the platform offers (needs <c>organization_egress:review</c>).
    /// </summary>
    [JsonPropertyName("accept")]
    public bool? Accept { get; init; }

    /// <summary>
    /// The kind of the resource the list is created with: the
    /// list is deleted with it unless something else attaches it.
    /// </summary>
    [JsonPropertyName("created_with_kind")]
    public string? CreatedWithKind { get; init; }

    /// <summary>The <c>created_with_name</c> property.</summary>
    [JsonPropertyName("created_with_name")]
    public string? CreatedWithName { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// Absent = off.
    /// </summary>
    [JsonPropertyName("inherit")]
    public bool? Inherit { get; init; }

    /// <summary>
    /// A DNS-1123 label of at most 50 characters; derived from <c>display_name</c> when absent.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>The <c>rules</c> property.</summary>
    [JsonPropertyName("rules")]
    public required IReadOnlyList<EgressRuleDto> Rules { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateEgressListRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Accept, other.Accept)
        && global::Hyperfluid.Equality.Equal(CreatedWithKind, other.CreatedWithKind)
        && global::Hyperfluid.Equality.Equal(CreatedWithName, other.CreatedWithName)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Inherit, other.Inherit)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Rules, other.Rules)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Accept));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedWithKind));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedWithName));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Inherit));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Rules));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
