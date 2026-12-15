// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrganizationDomain</c> object.</summary>
public sealed partial record OrganizationDomain
{
    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// DNS TXT record proving the domain: name and value to publish.
    /// </summary>
    [JsonPropertyName("verification_record_name")]
    public required string VerificationRecordName { get; init; }

    /// <summary>The <c>verification_record_value</c> property.</summary>
    [JsonPropertyName("verification_record_value")]
    public required string VerificationRecordValue { get; init; }

    /// <summary>The <c>verified</c> property.</summary>
    [JsonPropertyName("verified")]
    public required bool Verified { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationDomain? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(VerificationRecordName, other.VerificationRecordName)
        && global::Hyperfluid.Equality.Equal(VerificationRecordValue, other.VerificationRecordValue)
        && global::Hyperfluid.Equality.Equal(Verified, other.Verified)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(VerificationRecordName));
        hash.Add(global::Hyperfluid.Equality.Hash(VerificationRecordValue));
        hash.Add(global::Hyperfluid.Equality.Hash(Verified));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
