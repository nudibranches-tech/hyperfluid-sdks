// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EditPlanRequest</c> object.</summary>
public sealed partial record EditPlanRequest
{
    /// <summary>The <c>doc</c> property.</summary>
    [JsonPropertyName("doc")]
    public required PlanDoc Doc { get; init; }

    /// <summary>
    /// The hash of the Plan the caller edited: a Plan that moved since is 409 <c>plan_stale</c>.
    /// </summary>
    [JsonPropertyName("expected_hash")]
    public required string ExpectedHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EditPlanRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Doc, other.Doc)
        && global::Hyperfluid.Equality.Equal(ExpectedHash, other.ExpectedHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Doc));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectedHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
