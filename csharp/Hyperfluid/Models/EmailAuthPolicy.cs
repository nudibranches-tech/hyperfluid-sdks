// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the pipeline responds to email authentication failures (SPF/DKIM/DMARC).
/// Verdicts are always recorded in attachment metadata regardless of policy.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EmailAuthPolicy>))]
public readonly partial record struct EmailAuthPolicy(string Value) : IStringEnum<EmailAuthPolicy>
{
    /// <summary><c>permissive</c></summary>
    public static EmailAuthPolicy Permissive { get; } = new("permissive");

    /// <summary><c>reject_on_dmarc_fail</c></summary>
    public static EmailAuthPolicy RejectOnDmarcFail { get; } = new("reject_on_dmarc_fail");

    /// <summary><c>reject_on_any_auth_fail</c></summary>
    public static EmailAuthPolicy RejectOnAnyAuthFail { get; } = new("reject_on_any_auth_fail");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "permissive" or "reject_on_dmarc_fail" or "reject_on_any_auth_fail";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>permissive</c></summary>
        public const string Permissive = "permissive";

        /// <summary><c>reject_on_dmarc_fail</c></summary>
        public const string RejectOnDmarcFail = "reject_on_dmarc_fail";

        /// <summary><c>reject_on_any_auth_fail</c></summary>
        public const string RejectOnAnyAuthFail = "reject_on_any_auth_fail";
    }

    static EmailAuthPolicy IStringEnum<EmailAuthPolicy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EmailAuthPolicy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
