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
/// The job of an <c>application</c> deployment: exactly one of <c>jar</c> and <c>sql</c>.
/// </summary>
public sealed partial record FlinkJobDto
{
    /// <summary>The <c>allow_non_restored_state</c> property.</summary>
    [JsonPropertyName("allow_non_restored_state")]
    public bool? AllowNonRestoredState { get; init; }

    /// <summary>The <c>jar</c> property.</summary>
    [JsonPropertyName("jar")]
    public FlinkJarDto? Jar { get; init; }

    /// <summary>The <c>parallelism</c> property.</summary>
    [JsonPropertyName("parallelism")]
    public required int Parallelism { get; init; }

    /// <summary>The <c>sql</c> property.</summary>
    [JsonPropertyName("sql")]
    public FlinkSqlDto? Sql { get; init; }

    /// <summary>The <c>upgrade_mode</c> property.</summary>
    [JsonPropertyName("upgrade_mode")]
    public FlinkUpgradeModeDto? UpgradeMode { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkJobDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowNonRestoredState, other.AllowNonRestoredState)
        && global::Hyperfluid.Equality.Equal(Jar, other.Jar)
        && global::Hyperfluid.Equality.Equal(Parallelism, other.Parallelism)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(UpgradeMode, other.UpgradeMode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowNonRestoredState));
        hash.Add(global::Hyperfluid.Equality.Hash(Jar));
        hash.Add(global::Hyperfluid.Equality.Hash(Parallelism));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(UpgradeMode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
