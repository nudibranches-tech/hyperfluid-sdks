// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the ticket is about, chosen by the reporter. Used to route triage, not
/// to change behaviour.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TicketCategory>))]
public readonly partial record struct TicketCategory(string Value) : IStringEnum<TicketCategory>
{
    /// <summary><c>technical</c></summary>
    public static TicketCategory Technical { get; } = new("technical");

    /// <summary><c>billing</c></summary>
    public static TicketCategory Billing { get; } = new("billing");

    /// <summary><c>quota</c></summary>
    public static TicketCategory Quota { get; } = new("quota");

    /// <summary><c>bug</c></summary>
    public static TicketCategory Bug { get; } = new("bug");

    /// <summary><c>feature_request</c></summary>
    public static TicketCategory FeatureRequest { get; } = new("feature_request");

    /// <summary><c>other</c></summary>
    public static TicketCategory Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "technical" or "billing" or "quota" or "bug" or "feature_request" or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>technical</c></summary>
        public const string Technical = "technical";

        /// <summary><c>billing</c></summary>
        public const string Billing = "billing";

        /// <summary><c>quota</c></summary>
        public const string Quota = "quota";

        /// <summary><c>bug</c></summary>
        public const string Bug = "bug";

        /// <summary><c>feature_request</c></summary>
        public const string FeatureRequest = "feature_request";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static TicketCategory IStringEnum<TicketCategory>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TicketCategory(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
