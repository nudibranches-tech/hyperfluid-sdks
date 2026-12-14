// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ProductSummary</c> object.</summary>
public sealed partial record ProductSummary
{
    /// <summary>The <c>coverage</c> property.</summary>
    [JsonPropertyName("coverage")]
    public required Coverage Coverage { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>needs_owner</c> property.</summary>
    [JsonPropertyName("needs_owner")]
    public required bool NeedsOwner { get; init; }

    /// <summary>
    /// The Changes still in progress: drafts, Changes in review, and applied Changes whose code
    /// Production does not run yet.
    /// </summary>
    [JsonPropertyName("open_work")]
    public required int OpenWork { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public Team? Owner { get; init; }

    /// <summary>
    /// The group the product sits in; absent at the root.
    /// </summary>
    [JsonPropertyName("parent_id")]
    public Guid? ParentId { get; init; }

    /// <summary>The <c>production</c> property.</summary>
    [JsonPropertyName("production")]
    public PinnedRelease? Production { get; init; }

    /// <summary>The <c>production_release</c> property.</summary>
    [JsonPropertyName("production_release")]
    public int? ProductionRelease { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>staging</c> property.</summary>
    [JsonPropertyName("staging")]
    public PinnedRelease? Staging { get; init; }

    /// <summary>The <c>staging_release</c> property.</summary>
    [JsonPropertyName("staging_release")]
    public int? StagingRelease { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ProductSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Coverage, other.Coverage)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NeedsOwner, other.NeedsOwner)
        && global::Hyperfluid.Equality.Equal(OpenWork, other.OpenWork)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(ParentId, other.ParentId)
        && global::Hyperfluid.Equality.Equal(Production, other.Production)
        && global::Hyperfluid.Equality.Equal(ProductionRelease, other.ProductionRelease)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Staging, other.Staging)
        && global::Hyperfluid.Equality.Equal(StagingRelease, other.StagingRelease)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Coverage));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsOwner));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenWork));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(ParentId));
        hash.Add(global::Hyperfluid.Equality.Hash(Production));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductionRelease));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Staging));
        hash.Add(global::Hyperfluid.Equality.Hash(StagingRelease));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
