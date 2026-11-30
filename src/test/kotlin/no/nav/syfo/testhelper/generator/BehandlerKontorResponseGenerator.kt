package no.nav.syfo.testhelper.generator

import no.nav.syfo.behandler.domain.BehandlerKategori
import no.nav.syfo.behandler.fastlege.BehandlerKontorFraAdresseregisteretDTO
import no.nav.syfo.testhelper.UserConstants
import no.nav.syfo.testhelper.UserConstants.FASTLEGE_ANNEN_FNR
import no.nav.syfo.testhelper.UserConstants.FASTLEGE_FNR
import no.nav.syfo.testhelper.UserConstants.FASTLEGE_UTEN_KATEGORI_FNR
import no.nav.syfo.testhelper.UserConstants.HERID
import no.nav.syfo.testhelper.UserConstants.HPRID
import no.nav.syfo.testhelper.UserConstants.HPRID_INACTIVE
import no.nav.syfo.testhelper.UserConstants.HPRID_UTEN_KATEGORI
import no.nav.syfo.testhelper.UserConstants.OTHER_HERID

fun generateBehandlerKontorResponse(
    kontorHerId: Int,
    aktiv: Boolean = true,
) = BehandlerKontorFraAdresseregisteretDTO(
    aktiv = aktiv,
    herId = kontorHerId,
    navn = "Fastlegens kontor",
    visningsnavn = "Fastlegens kontor visningsnavn",
    besoksadresse = null,
    postadresse = generateBehandlerKontorAdresse(),
    telefon = "",
    epost = "",
    orgnummer = UserConstants.ORGNR_KONTOR_OK,
    behandlere = if (kontorHerId != UserConstants.HERID_KONTOR_MED_TJENESTER) {
        mutableListOf(
            generateBehandlerFraAdresseregisteret(HPRID_INACTIVE),
            if (kontorHerId == UserConstants.HERID_PSYKOLOG_KONTOR_OK) {
                generatePsykologBehandlerFraAdresseregisteret(HPRID)
            } else {
                generateBehandlerFraAdresseregisteret(HPRID)
            },
            generateBehandlerFraAdresseregisteret(HPRID_UTEN_KATEGORI),
        ).also {
            it.addAll(
                if (kontorHerId == UserConstants.HERID_KONTOR_MED_SAMME_BEHANDLER_AKTIV_OG_INAKTIV) {
                    listOf(generateBehandlerFraAdresseregisteret(HPRID).copy(aktiv = false, herId = OTHER_HERID))
                } else {
                    emptyList()
                }
            )
        }
    } else {
        emptyList()
    },
    tjenester = if (kontorHerId == UserConstants.HERID_KONTOR_MED_TJENESTER) {
        listOf(
            generateTjenesteFraAdresseregisteret(herId = UserConstants.TJENESTE_HERID),
            generateTjenesteFraAdresseregisteret(herId = UserConstants.TJENESTE_HERID_INACTIVE, aktiv = false),
        )
    } else {
        emptyList()
    },
)

fun generateTjenesteFraAdresseregisteret(
    herId: Int,
    aktiv: Boolean = true,
) = BehandlerKontorFraAdresseregisteretDTO.TjenesteFraAdresseregisteretDTO(
    aktiv = aktiv,
    herId = herId,
    navn = "Tjeneste $herId",
    visningsnavn = UserConstants.TJENESTE_NAVN,
)

fun generateBehandlerKontorAdresse() = BehandlerKontorFraAdresseregisteretDTO.Adresse(
    adresse = "Storgata 1",
    postnummer = "0651",
    poststed = "Oslo",
)

fun generateBehandlerFraAdresseregisteret(
    hprId: Int,
) = BehandlerKontorFraAdresseregisteretDTO.BehandlerFraAdresseregisteretDTO(
    aktiv = hprId != HPRID_INACTIVE,
    fornavn = UserConstants.BEHANDLER_FORNAVN,
    mellomnavn = null,
    etternavn = UserConstants.BEHANDLER_ETTERNAVN,
    personIdent = if (hprId == HPRID) FASTLEGE_FNR.value else if (hprId == HPRID_UTEN_KATEGORI) FASTLEGE_UTEN_KATEGORI_FNR.value else FASTLEGE_ANNEN_FNR.value,
    herId = if (hprId == HPRID || hprId == HPRID_UTEN_KATEGORI) HERID else OTHER_HERID,
    hprId = hprId,
    kategori = if (hprId == HPRID_UTEN_KATEGORI) null else BehandlerKategori.LEGE.kategoriKode,
)

fun generatePsykologBehandlerFraAdresseregisteret(
    hprId: Int,
) = BehandlerKontorFraAdresseregisteretDTO.BehandlerFraAdresseregisteretDTO(
    aktiv = hprId != HPRID_INACTIVE,
    fornavn = UserConstants.BEHANDLER_FORNAVN,
    mellomnavn = null,
    etternavn = UserConstants.BEHANDLER_ETTERNAVN,
    personIdent = if (hprId == HPRID) FASTLEGE_FNR.value else if (hprId == HPRID_UTEN_KATEGORI) FASTLEGE_UTEN_KATEGORI_FNR.value else FASTLEGE_ANNEN_FNR.value,
    herId = if (hprId == HPRID || hprId == HPRID_UTEN_KATEGORI) HERID else OTHER_HERID,
    hprId = hprId,
    kategori = BehandlerKategori.PSYKOLOG.kategoriKode,
)
