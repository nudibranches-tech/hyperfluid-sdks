// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchBackupTargetCrdRequestBody</c> object.</summary>
public sealed partial record PatchBackupTargetCrdRequestBody
{
    /// <summary>The <c>access_key_secret_name</c> property.</summary>
    [JsonPropertyName("access_key_secret_name")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> AccessKeySecretName { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>destination_path</c> property.</summary>
    [JsonPropertyName("destination_path")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> DestinationPath { get; init; }

    /// <summary>The <c>endpoint_url</c> property.</summary>
    [JsonPropertyName("endpoint_url")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> EndpointUrl { get; init; }

    /// <summary>
    /// Days of backups and WAL archives to keep before expiring them, 1..=35.
    /// </summary>
    [JsonPropertyName("retention_days")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> RetentionDays { get; init; }

    /// <summary>The <c>secret_access_key_secret_name</c> property.</summary>
    [JsonPropertyName("secret_access_key_secret_name")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> SecretAccessKeySecretName { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchBackupTargetCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKeySecretName, other.AccessKeySecretName)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DestinationPath, other.DestinationPath)
        && global::Hyperfluid.Equality.Equal(EndpointUrl, other.EndpointUrl)
        && global::Hyperfluid.Equality.Equal(RetentionDays, other.RetentionDays)
        && global::Hyperfluid.Equality.Equal(SecretAccessKeySecretName, other.SecretAccessKeySecretName)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKeySecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPath));
        hash.Add(global::Hyperfluid.Equality.Hash(EndpointUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretAccessKeySecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
