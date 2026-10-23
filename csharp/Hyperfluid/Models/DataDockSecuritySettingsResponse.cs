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
/// Response for datadock security settings.
/// </summary>
public sealed partial record DataDockSecuritySettingsResponse
{
    /// <summary>The <c>column_label_matching</c> property.</summary>
    [JsonPropertyName("column_label_matching")]
    public required bool ColumnLabelMatching { get; init; }

    /// <summary>The <c>contextual_restrictions_enabled</c> property.</summary>
    [JsonPropertyName("contextual_restrictions_enabled")]
    public required bool ContextualRestrictionsEnabled { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_access_baseline</c> property.</summary>
    [JsonPropertyName("data_access_baseline")]
    public DataAccessBaseline? DataAccessBaseline { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>office_hours_enabled</c> property.</summary>
    [JsonPropertyName("office_hours_enabled")]
    public bool? OfficeHoursEnabled { get; init; }

    /// <summary>The <c>read_only_mode</c> property.</summary>
    [JsonPropertyName("read_only_mode")]
    public required bool ReadOnlyMode { get; init; }

    /// <summary>The <c>rls_enabled_catalogs</c> property.</summary>
    [JsonPropertyName("rls_enabled_catalogs")]
    public required IReadOnlyList<string> RlsEnabledCatalogs { get; init; }

    /// <summary>The <c>rls_enabled_schemas</c> property.</summary>
    [JsonPropertyName("rls_enabled_schemas")]
    public required IReadOnlyList<string> RlsEnabledSchemas { get; init; }

    /// <summary>The <c>rls_enabled_tables</c> property.</summary>
    [JsonPropertyName("rls_enabled_tables")]
    public required IReadOnlyList<string> RlsEnabledTables { get; init; }

    /// <summary>The <c>rls_label_column</c> property.</summary>
    [JsonPropertyName("rls_label_column")]
    public required string RlsLabelColumn { get; init; }

    /// <summary>The <c>sensitivity_enforcement</c> property.</summary>
    [JsonPropertyName("sensitivity_enforcement")]
    public required bool SensitivityEnforcement { get; init; }

    /// <summary>The <c>table_label_matching</c> property.</summary>
    [JsonPropertyName("table_label_matching")]
    public required bool TableLabelMatching { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockSecuritySettingsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ColumnLabelMatching, other.ColumnLabelMatching)
        && global::Hyperfluid.Equality.Equal(ContextualRestrictionsEnabled, other.ContextualRestrictionsEnabled)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataAccessBaseline, other.DataAccessBaseline)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(OfficeHoursEnabled, other.OfficeHoursEnabled)
        && global::Hyperfluid.Equality.Equal(ReadOnlyMode, other.ReadOnlyMode)
        && global::Hyperfluid.Equality.Equal(RlsEnabledCatalogs, other.RlsEnabledCatalogs)
        && global::Hyperfluid.Equality.Equal(RlsEnabledSchemas, other.RlsEnabledSchemas)
        && global::Hyperfluid.Equality.Equal(RlsEnabledTables, other.RlsEnabledTables)
        && global::Hyperfluid.Equality.Equal(RlsLabelColumn, other.RlsLabelColumn)
        && global::Hyperfluid.Equality.Equal(SensitivityEnforcement, other.SensitivityEnforcement)
        && global::Hyperfluid.Equality.Equal(TableLabelMatching, other.TableLabelMatching)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ColumnLabelMatching));
        hash.Add(global::Hyperfluid.Equality.Hash(ContextualRestrictionsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataAccessBaseline));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnlyMode));
        hash.Add(global::Hyperfluid.Equality.Hash(RlsEnabledCatalogs));
        hash.Add(global::Hyperfluid.Equality.Hash(RlsEnabledSchemas));
        hash.Add(global::Hyperfluid.Equality.Hash(RlsEnabledTables));
        hash.Add(global::Hyperfluid.Equality.Hash(RlsLabelColumn));
        hash.Add(global::Hyperfluid.Equality.Hash(SensitivityEnforcement));
        hash.Add(global::Hyperfluid.Equality.Hash(TableLabelMatching));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
