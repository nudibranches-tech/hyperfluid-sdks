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
/// One app of the catalog.
/// </summary>
public sealed partial record PortfolioApp
{
    /// <summary>
    /// Some work is in progress: a draft, a version in review, or an applied one not in use yet.
    /// </summary>
    [JsonPropertyName("changing")]
    public required bool Changing { get; init; }

    /// <summary>
    /// The version in use has a part exposed on its public route, so reachable from outside the
    /// organization; absent when nothing is in use.
    /// </summary>
    [JsonPropertyName("exposed")]
    public bool? Exposed { get; init; }

    /// <summary>The <c>health</c> property.</summary>
    [JsonPropertyName("health")]
    public required AppHealth Health { get; init; }

    /// <summary>The <c>in_use</c> property.</summary>
    [JsonPropertyName("in_use")]
    public PinnedRelease? InUse { get; init; }

    /// <summary>
    /// What the AI models of the version in use are for (<c>chat</c>, <c>ocr</c>...), each once.
    /// </summary>
    [JsonPropertyName("model_purposes")]
    public required IReadOnlyList<string> ModelPurposes { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public Team? Owner { get; init; }

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public required Guid ProductId { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>
    /// Part of the app's state could not be read (its next step, or its version in use): the
    /// row shows what was read.
    /// </summary>
    [JsonPropertyName("unread")]
    public required bool Unread { get; init; }

    /// <summary>
    /// The kinds of resource the version in use has, each once.
    /// </summary>
    [JsonPropertyName("uses")]
    public required IReadOnlyList<YggResourceKind> Uses { get; init; }

    /// <summary>The <c>waiting</c> property.</summary>
    [JsonPropertyName("waiting")]
    public PortfolioWaiting? Waiting { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PortfolioApp? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Changing, other.Changing)
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(Health, other.Health)
        && global::Hyperfluid.Equality.Equal(InUse, other.InUse)
        && global::Hyperfluid.Equality.Equal(ModelPurposes, other.ModelPurposes)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Unread, other.Unread)
        && global::Hyperfluid.Equality.Equal(Uses, other.Uses)
        && global::Hyperfluid.Equality.Equal(Waiting, other.Waiting)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Changing));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(Health));
        hash.Add(global::Hyperfluid.Equality.Hash(InUse));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelPurposes));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Unread));
        hash.Add(global::Hyperfluid.Equality.Hash(Uses));
        hash.Add(global::Hyperfluid.Equality.Hash(Waiting));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
