// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateProductRequest</c> object.</summary>
public sealed partial record UpdateProductRequest
{
    /// <summary>The <c>clear_steward</c> property.</summary>
    [JsonPropertyName("clear_steward")]
    public bool? ClearSteward { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Name { get; init; }

    /// <summary>The <c>owner_group_id</c> property.</summary>
    [JsonPropertyName("owner_group_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> OwnerGroupId { get; init; }

    /// <summary>
    /// Production's harbor, under the same rule.
    /// </summary>
    [JsonPropertyName("production_harbor_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> ProductionHarborId { get; init; }

    /// <summary>
    /// Preview's harbor: only the catalog's own, the one every environment is in. Any other is
    /// refused with 409 <c>harbor_not_in_catalog</c> (ADR-0060 D12).
    /// </summary>
    [JsonPropertyName("staging_harbor_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> StagingHarborId { get; init; }

    /// <summary>The <c>steward_group_id</c> property.</summary>
    [JsonPropertyName("steward_group_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> StewardGroupId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateProductRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClearSteward, other.ClearSteward)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OwnerGroupId, other.OwnerGroupId)
        && global::Hyperfluid.Equality.Equal(ProductionHarborId, other.ProductionHarborId)
        && global::Hyperfluid.Equality.Equal(StagingHarborId, other.StagingHarborId)
        && global::Hyperfluid.Equality.Equal(StewardGroupId, other.StewardGroupId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClearSteward));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerGroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductionHarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(StagingHarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(StewardGroupId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
