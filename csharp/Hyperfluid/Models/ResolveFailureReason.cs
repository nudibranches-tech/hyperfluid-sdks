// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a check produced no image. The app keeps running the last good one.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResolveFailureReason>))]
public readonly partial record struct ResolveFailureReason(string Value) : IStringEnum<ResolveFailureReason>
{
    /// <summary><c>FetchFailed</c></summary>
    public static ResolveFailureReason FetchFailed { get; } = new("FetchFailed");

    /// <summary><c>CredentialNotFound</c></summary>
    public static ResolveFailureReason CredentialNotFound { get; } = new("CredentialNotFound");

    /// <summary><c>CredentialRejected</c></summary>
    public static ResolveFailureReason CredentialRejected { get; } = new("CredentialRejected");

    /// <summary><c>RateLimited</c></summary>
    public static ResolveFailureReason RateLimited { get; } = new("RateLimited");

    /// <summary><c>InvalidSource</c></summary>
    public static ResolveFailureReason InvalidSource { get; } = new("InvalidSource");

    /// <summary><c>FileNotFound</c></summary>
    public static ResolveFailureReason FileNotFound { get; } = new("FileNotFound");

    /// <summary><c>InvalidFile</c></summary>
    public static ResolveFailureReason InvalidFile { get; } = new("InvalidFile");

    /// <summary><c>PullSecretNotFound</c></summary>
    public static ResolveFailureReason PullSecretNotFound { get; } = new("PullSecretNotFound");

    /// <summary><c>TooManyTags</c></summary>
    public static ResolveFailureReason TooManyTags { get; } = new("TooManyTags");

    /// <summary><c>NoMatchingTag</c></summary>
    public static ResolveFailureReason NoMatchingTag { get; } = new("NoMatchingTag");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "FetchFailed"
                or "CredentialNotFound"
                or "CredentialRejected"
                or "RateLimited"
                or "InvalidSource"
                or "FileNotFound"
                or "InvalidFile"
                or "PullSecretNotFound"
                or "TooManyTags"
                or "NoMatchingTag";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>FetchFailed</c></summary>
        public const string FetchFailed = "FetchFailed";

        /// <summary><c>CredentialNotFound</c></summary>
        public const string CredentialNotFound = "CredentialNotFound";

        /// <summary><c>CredentialRejected</c></summary>
        public const string CredentialRejected = "CredentialRejected";

        /// <summary><c>RateLimited</c></summary>
        public const string RateLimited = "RateLimited";

        /// <summary><c>InvalidSource</c></summary>
        public const string InvalidSource = "InvalidSource";

        /// <summary><c>FileNotFound</c></summary>
        public const string FileNotFound = "FileNotFound";

        /// <summary><c>InvalidFile</c></summary>
        public const string InvalidFile = "InvalidFile";

        /// <summary><c>PullSecretNotFound</c></summary>
        public const string PullSecretNotFound = "PullSecretNotFound";

        /// <summary><c>TooManyTags</c></summary>
        public const string TooManyTags = "TooManyTags";

        /// <summary><c>NoMatchingTag</c></summary>
        public const string NoMatchingTag = "NoMatchingTag";
    }

    static ResolveFailureReason IStringEnum<ResolveFailureReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResolveFailureReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
