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
/// A cut declaration (#5723): the object the cut was written to, who owns the
/// cut, and why. The cut is what the operator reconciles into a closed path.
/// </summary>
public sealed partial record EdgeCut
{
    /// <summary>The <c>cut_at</c> property.</summary>
    [JsonPropertyName("cut_at")]
    public required DateTimeOffset CutAt { get; init; }

    /// <summary>
    /// Who cut it, for a cut the organization owns. A platform cut does not
    /// name the administrator to the organization.
    /// </summary>
    [JsonPropertyName("cut_by")]
    public string? CutBy { get; init; }

    /// <summary>The <c>declaration</c> property.</summary>
    [JsonPropertyName("declaration")]
    public required DeclaredBy Declaration { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public required CutOwner Owner { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EdgeCut? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CutAt, other.CutAt)
        && global::Hyperfluid.Equality.Equal(CutBy, other.CutBy)
        && global::Hyperfluid.Equality.Equal(Declaration, other.Declaration)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CutAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CutBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Declaration));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
