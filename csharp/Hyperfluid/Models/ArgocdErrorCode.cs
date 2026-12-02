// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The machine-readable reason of a refusal, stable across releases.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdErrorCode>))]
public readonly partial record struct ArgocdErrorCode(string Value) : IStringEnum<ArgocdErrorCode>
{
    /// <summary><c>ARGOCD_NOT_CONNECTED</c></summary>
    public static ArgocdErrorCode ArgocdNotConnected { get; } = new("ARGOCD_NOT_CONNECTED");

    /// <summary><c>ARGOCD_UNREACHABLE</c></summary>
    public static ArgocdErrorCode ArgocdUnreachable { get; } = new("ARGOCD_UNREACHABLE");

    /// <summary><c>ARGOCD_TOKEN_REJECTED</c></summary>
    public static ArgocdErrorCode ArgocdTokenRejected { get; } = new("ARGOCD_TOKEN_REJECTED");

    /// <summary><c>ARGOCD_PROJECT_TOO_LARGE</c></summary>
    public static ArgocdErrorCode ArgocdProjectTooLarge { get; } = new("ARGOCD_PROJECT_TOO_LARGE");

    /// <summary><c>ARGOCD_BUSY</c></summary>
    public static ArgocdErrorCode ArgocdBusy { get; } = new("ARGOCD_BUSY");

    /// <summary><c>ARGOCD_INVALID</c></summary>
    public static ArgocdErrorCode ArgocdInvalid { get; } = new("ARGOCD_INVALID");

    /// <summary><c>ARGOCD_PRECONDITION</c></summary>
    public static ArgocdErrorCode ArgocdPrecondition { get; } = new("ARGOCD_PRECONDITION");

    /// <summary><c>ARGOCD_APP_NOT_IN_ENVIRONMENT</c></summary>
    public static ArgocdErrorCode ArgocdAppNotInEnvironment { get; } = new("ARGOCD_APP_NOT_IN_ENVIRONMENT");

    /// <summary><c>ARGOCD_APP_READ_ONLY</c></summary>
    public static ArgocdErrorCode ArgocdAppReadOnly { get; } = new("ARGOCD_APP_READ_ONLY");

    /// <summary><c>ARGOCD_APP_GENERATED</c></summary>
    public static ArgocdErrorCode ArgocdAppGenerated { get; } = new("ARGOCD_APP_GENERATED");

    /// <summary><c>ARGOCD_REVISION_LOCKED</c></summary>
    public static ArgocdErrorCode ArgocdRevisionLocked { get; } = new("ARGOCD_REVISION_LOCKED");

    /// <summary><c>ARGOCD_OPEN_RECORDS</c></summary>
    public static ArgocdErrorCode ArgocdOpenRecords { get; } = new("ARGOCD_OPEN_RECORDS");

    /// <summary><c>ARGOCD_URL_REFUSED</c></summary>
    public static ArgocdErrorCode ArgocdUrlRefused { get; } = new("ARGOCD_URL_REFUSED");

    /// <summary><c>ARGOCD_TOKEN_REQUIRED</c></summary>
    public static ArgocdErrorCode ArgocdTokenRequired { get; } = new("ARGOCD_TOKEN_REQUIRED");

    /// <summary><c>ARGOCD_VERSION_UNSUPPORTED</c></summary>
    public static ArgocdErrorCode ArgocdVersionUnsupported { get; } = new("ARGOCD_VERSION_UNSUPPORTED");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "ARGOCD_NOT_CONNECTED"
                or "ARGOCD_UNREACHABLE"
                or "ARGOCD_TOKEN_REJECTED"
                or "ARGOCD_PROJECT_TOO_LARGE"
                or "ARGOCD_BUSY"
                or "ARGOCD_INVALID"
                or "ARGOCD_PRECONDITION"
                or "ARGOCD_APP_NOT_IN_ENVIRONMENT"
                or "ARGOCD_APP_READ_ONLY"
                or "ARGOCD_APP_GENERATED"
                or "ARGOCD_REVISION_LOCKED"
                or "ARGOCD_OPEN_RECORDS"
                or "ARGOCD_URL_REFUSED"
                or "ARGOCD_TOKEN_REQUIRED"
                or "ARGOCD_VERSION_UNSUPPORTED";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ARGOCD_NOT_CONNECTED</c></summary>
        public const string ArgocdNotConnected = "ARGOCD_NOT_CONNECTED";

        /// <summary><c>ARGOCD_UNREACHABLE</c></summary>
        public const string ArgocdUnreachable = "ARGOCD_UNREACHABLE";

        /// <summary><c>ARGOCD_TOKEN_REJECTED</c></summary>
        public const string ArgocdTokenRejected = "ARGOCD_TOKEN_REJECTED";

        /// <summary><c>ARGOCD_PROJECT_TOO_LARGE</c></summary>
        public const string ArgocdProjectTooLarge = "ARGOCD_PROJECT_TOO_LARGE";

        /// <summary><c>ARGOCD_BUSY</c></summary>
        public const string ArgocdBusy = "ARGOCD_BUSY";

        /// <summary><c>ARGOCD_INVALID</c></summary>
        public const string ArgocdInvalid = "ARGOCD_INVALID";

        /// <summary><c>ARGOCD_PRECONDITION</c></summary>
        public const string ArgocdPrecondition = "ARGOCD_PRECONDITION";

        /// <summary><c>ARGOCD_APP_NOT_IN_ENVIRONMENT</c></summary>
        public const string ArgocdAppNotInEnvironment = "ARGOCD_APP_NOT_IN_ENVIRONMENT";

        /// <summary><c>ARGOCD_APP_READ_ONLY</c></summary>
        public const string ArgocdAppReadOnly = "ARGOCD_APP_READ_ONLY";

        /// <summary><c>ARGOCD_APP_GENERATED</c></summary>
        public const string ArgocdAppGenerated = "ARGOCD_APP_GENERATED";

        /// <summary><c>ARGOCD_REVISION_LOCKED</c></summary>
        public const string ArgocdRevisionLocked = "ARGOCD_REVISION_LOCKED";

        /// <summary><c>ARGOCD_OPEN_RECORDS</c></summary>
        public const string ArgocdOpenRecords = "ARGOCD_OPEN_RECORDS";

        /// <summary><c>ARGOCD_URL_REFUSED</c></summary>
        public const string ArgocdUrlRefused = "ARGOCD_URL_REFUSED";

        /// <summary><c>ARGOCD_TOKEN_REQUIRED</c></summary>
        public const string ArgocdTokenRequired = "ARGOCD_TOKEN_REQUIRED";

        /// <summary><c>ARGOCD_VERSION_UNSUPPORTED</c></summary>
        public const string ArgocdVersionUnsupported = "ARGOCD_VERSION_UNSUPPORTED";
    }

    static ArgocdErrorCode IStringEnum<ArgocdErrorCode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdErrorCode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
